package cn.j3code.user.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.generator.RandomGenerator;
import cn.hutool.core.util.RandomUtil;
import cn.j3code.common.annotation.DistributedLock;
import cn.j3code.common.config.ParameterConfig;
import cn.j3code.common.config.SendSmsConfig;
import cn.j3code.config.constant.ServerNameConstants;
import cn.j3code.config.enums.MerchantStatusEnum;
import cn.j3code.config.enums.SuccessFailStatusEnum;
import cn.j3code.config.exception.LoginAuthException;
import cn.j3code.config.exception.RegisterAuthException;
import cn.j3code.config.exception.SendSmsAuthException;
import cn.j3code.config.exception.TokenAuthException;
import cn.j3code.config.util.SbUtil;
import cn.j3code.config.util.SendSmsUtil;
import cn.j3code.config.vo.feign.merchant.MerchantFeignInfoVO;
import cn.j3code.config.vo.feign.user.UserVO;
import cn.j3code.feignapi.WxAuthApi;
import cn.j3code.feignapi.dto.GetTokenDTO;
import cn.j3code.feignapi.dto.WxCodeDTO;
import cn.j3code.feignapi.request.GetTokenRequest;
import cn.j3code.feignapi.request.GetWxCodeRequest;
import cn.j3code.user.api.v1.request.RegisterRequest;
import cn.j3code.user.api.v1.request.SendSmsRequest;
import cn.j3code.user.api.v1.vo.WxCodeVO;
import cn.j3code.user.client.feign.MerchantFeignClient;
import cn.j3code.user.converter.UserConverter;
import cn.j3code.user.enums.SendSmsTypeEnum;
import cn.j3code.user.po.SmsLog;
import cn.j3code.user.po.User;
import cn.j3code.user.service.AuthService;
import cn.j3code.user.service.SmsLogService;
import cn.j3code.user.service.UserService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.service.impl
 * @createTime 2023/6/11 - 11:17
 * @description
 */
@Slf4j
@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final UserConverter userConverter;
    private final SmsLogService smsLogService;
    private final SendSmsConfig sendSmsConfig;
    private final ParameterConfig parameterConfig;
    private final WxAuthApi wxAuthApi;
    private final RedisTemplate<String, Object> redisTemplate;
    private final ApplicationContext applicationContext;
    private final MerchantFeignClient merchantFeignClient;

    @Override
    public WxCodeVO getWxCode() {
        // 获取 token
        GetTokenDTO token = wxAuthApi.getToken(
                new GetTokenRequest()
                        .setAppid(parameterConfig.getAppid())
                        .setSecret(parameterConfig.getSecret()));

        // 获取 图片
        GetWxCodeRequest wxCodeRequest =
                new GetWxCodeRequest()
                        .setToken(token.getAccessToken())
                        .setScene("sb:wxcode:" + RandomUtil.randomString(2) + RandomUtil.randomNumbers(4));
        WxCodeDTO wxCode = wxAuthApi.getWxCode(wxCodeRequest);

        // 返回结果
        return new WxCodeVO()
                .setScene(wxCodeRequest.getScene())
                .setWxCode(wxCode.getWxCode());
    }

    @Override
    public String scanWxCodeSuccess(String scene) {
        if (Boolean.FALSE.equals(redisTemplate.hasKey(scene))) {
            throw new TokenAuthException("登陆失败，未扫码或长时间未确认！");
        }
        String wxAuthInfo = (String) redisTemplate.opsForValue().get(scene);

        JSONObject wxAuthInfoJson = JSON.parseObject(wxAuthInfo);
        User user = userService.lambdaQuery()
                .eq(User::getOpenid, wxAuthInfoJson.get("openid").toString())
                .one();

        if (Objects.isNull(user)) {
            user = new User();
            user.setAvatarUrl(wxAuthInfoJson.get("avatarUrl").toString());
            user.setNickName(wxAuthInfoJson.get("nickName").toString());
            user.setOpenid(wxAuthInfoJson.get("openid").toString());
            userService.save(user);
        }

        String tokenStr = SbUtil.getTokenStr();
        redisTemplate.opsForValue()
                .set(SbUtil.loginRedisKey(tokenStr), JSON.toJSONString(user), ServerNameConstants.AUTH_KEY_EXPIRED_TIME);
        return tokenStr;
    }

    @Override
    public String getCaptcha() {
        // 生成 图形验证码
        RandomGenerator randomGenerator = new RandomGenerator("abcdefghjkmnopqrstuvwxyz023456789", 4);
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(100, 42, 4, 60);
        lineCaptcha.setGenerator(randomGenerator);
        lineCaptcha.createCode();

        // 获取 base64 字符串 和 code 值
        String base64 = "data:image/png;base64," + lineCaptcha.getImageBase64();
        String code = lineCaptcha.getCode();

        log.info("图形验证码内容：{}", code);
        log.debug("图形验证码base64：{}", base64);

        // 根据 code ，生成 redis 的 key，登录或注册时需要验证
        String key = SbUtil.captchaRedisKey(code);
        // 存入 redis
        redisTemplate.opsForValue().set(key, code, ServerNameConstants.CAPTCHA_KEY_EXPIRED_TIME);

        return base64;
    }

    @Override
    public void sendSms(SendSmsRequest request) {

        if (SendSmsTypeEnum.REGISTER.equals(request.getSendSmsType())) {
            // 校验
            checkPhoneAndRegisterAndKey(request.getPhone(), SbUtil.captchaRedisKey(request.getCode()));
        } else if (SendSmsTypeEnum.LOGIN.equals(request.getSendSmsType())) {
            // 校验
            checkPhoneAndLoginAndKey(request.getPhone(), SbUtil.captchaRedisKey(request.getCode()));
        }

        // 短信 60s 间隔发送校验
        if (Boolean.TRUE.equals(redisTemplate.hasKey(SbUtil.getNextSendSmsRedisKey(request.getSendSmsType().getValue(), request.getPhone())))) {
            throw new SendSmsAuthException("短信发送频繁！");
        }

        // 开始发送短信验证码

        // 生成 6 位数字验证码
        String smsCode = RandomUtil.randomNumbers(6);

        // 记录
        SmsLog smsLog = new SmsLog()
                .setPhone(request.getPhone())
                .setRemark(String.format("用户" + request.getSendSmsType().getDescription() + "短信验证码发送:%s", smsCode));

        // 封装短信发送参数
        final var smsRequest = new SendSmsUtil.SendSmsRequest()
                .setSmsSdkAppId(sendSmsConfig.getSmsSdkAppId())
                .setSecretId(sendSmsConfig.getSecretId())
                .setSecretKey(sendSmsConfig.getSecretKey())
                .setSignName(sendSmsConfig.getSignName())
                .setTemplateId(request.getSendSmsType().getTemplateId())
                .setPhone(request.getPhone())
                // 设置验证码、过期时间，因为短信模板有2个占位符
                .setTemplateParamSet(new String[]{smsCode, "" + ServerNameConstants.SMS_KEY_EXPIRED_TIME.get(ChronoUnit.SECONDS) / 60});


        /**
         * 存入 redis，校验用户的注册逻辑
         * 这里是 先存 redis ，再发送 短信
         */
        String smsRedisKey = SbUtil.smsRedisKey(request.getPhone() + ":" + smsCode);
        redisTemplate.opsForValue().set(smsRedisKey, smsCode, ServerNameConstants.SMS_KEY_EXPIRED_TIME);

        // 发送短信验证码并获取结果
        smsLog.setStatus(SendSmsUtil.sendSms(smsRequest) ? SuccessFailStatusEnum.SUCCESS : SuccessFailStatusEnum.FAIL);

        try {
            // 保存发送日志
            smsLogService.save(smsLog);
        } catch (Exception e) {
            log.error("保存短信发送记录失败：", e);
        }

        if (SuccessFailStatusEnum.FAIL.equals(smsLog.getStatus())) {
            // 发送短信失败，将上一步存入 redis 的数据删除
            redisTemplate.delete(SbUtil.smsRedisKey(smsRedisKey));
            // 抛错
            throw new SendSmsAuthException("短信发送失败！");
        }

        try {
            // 发送短信成功，那么下一次发送短信需要等 60s
            redisTemplate.opsForValue().set(SbUtil.getNextSendSmsRedisKey(request.getSendSmsType().getValue(), request.getPhone()),
                    request.getPhone(),
                    ServerNameConstants.NEXT_SEND_SMS_KEY_EXPIRED_TIME
            );
        } catch (Exception e) {
            // 这只是一个限制，如果出错了，也不要紧，所以不做处理
        }

        /**
         * 先 redis 再 发短信 能够避免 短信被 redis 影响，什么意思？
         * 如果先短信后 redis，那如果短信发送成功了，后redis报错，那整个业务久报错了，咱们的页面显出出错，但用户却收到短信了
         * 这是不是就是一个问题了，所以这里需要先 redis 再 短信
         */
    }

    /**
     * 加分布式锁，确保此功能原子
     *
     * @param key code 再 redis 中对应的 key
     */
    @DistributedLock(key = "check-code-{1}", lockFail = true, failMessage = "请求频繁，稍后重试！")
    public void checkey(String key) {
        // 校验图形验证码是否正确
        if (Boolean.FALSE.equals(redisTemplate.hasKey(key))) {
            throw new SendSmsAuthException("验证码不正确或已过期！");
        }
        // 证码成功，删除 key，防止多次提交，多次发送短信
        redisTemplate.delete(key);
    }

    /**
     * 校验电话号码是否合格，是否已经注册，key 是否正确
     *
     * @param phone
     * @param key
     */
    public void checkPhoneAndRegisterAndKey(String phone, String key) {
        // 校验电话号码
        if (Boolean.FALSE.equals(SbUtil.checkPhone(phone))) {
            throw new SendSmsAuthException("请正确输入电话号码！");
        }

        // 是否注册
        User user = userService.lambdaQuery()
                .eq(User::getPhone, phone)
                .one();
        if (Objects.nonNull(user)) {
            throw new RegisterAuthException("电话号码已存在，请直接登录！");
        }

        // key 是否存在
        applicationContext.getBean(AuthServiceImpl.class).checkey(key);
    }

    /**
     * 校验电话号码是否合格，是否未注册，key 是否正确
     *
     * @param phone
     * @param key
     */
    public void checkPhoneAndLoginAndKey(String phone, String key) {
        // 校验电话号码
        if (Boolean.FALSE.equals(SbUtil.checkPhone(phone))) {
            throw new SendSmsAuthException("请正确输入电话号码！");
        }

        // key 是否存在
        applicationContext.getBean(AuthServiceImpl.class).checkey(key);

        // 是否注册
        User user = userService.lambdaQuery()
                .eq(User::getPhone, phone)
                .one();
        if (Objects.isNull(user)) {
            throw new LoginAuthException("电话号码不存在，请注册！");
        }
    }

    @Override
    public void register(RegisterRequest request) {
        // 校验
        checkPhoneAndRegisterAndKey(request.getPhone(), SbUtil.smsRedisKey(request.getPhone() + ":" + request.getSmsCode()));

        // 创建并保存用户对象
        boolean isSave = userService.save(new User()
                .setNickName(parameterConfig.getUserNamePrefix() + "-" + RandomUtil.randomString(6))
                .setPhone(request.getPhone())
                .setPassword(request.getPassword()));

        if (Boolean.FALSE.equals(isSave)) {
            throw new RegisterAuthException("注册失败，请联系管理员！");
        }
    }

    @Override
    public String loginBySms(String phone, String smsCode) {
        // 校验电话号码
        if (Boolean.FALSE.equals(SbUtil.checkPhone(phone))) {
            throw new SendSmsAuthException("请正确输入电话号码！");
        }

        // 是否注册
        User user = userService.lambdaQuery()
                .eq(User::getPhone, phone)
                .one();
        if (Objects.isNull(user)) {
            throw new LoginAuthException("电话号码不存在，请注册！");
        }

        // key 是否存在
        applicationContext.getBean(AuthServiceImpl.class).checkey(SbUtil.smsRedisKey(phone + ":" + smsCode));

        UserVO userVO = userConverter.converterToVo(user);
        // 存入 是否是商户字段
        MerchantFeignInfoVO merchantInfo = merchantFeignClient.infoByUserId(user.getId());
        if (Objects.nonNull(merchantInfo) && MerchantStatusEnum.VALIDITY.equals(merchantInfo.getStatus())) {
            userVO.setMerchant(1);
            userVO.setMerchantId(merchantInfo.getId());
        } else {
            userVO.setMerchant(0);
        }

        // 返回 token
        return createTokenAndSaveRedis(userVO);
    }

    private String createTokenAndSaveRedis(UserVO userVO) {
        // 删除用户以前登录过的 token，使得同一个账号在本系统中只有一个登录 token
        redisTemplate.delete(redisTemplate.keys(SbUtil.loginRedisKey(userVO.getPhone() + "-*")));
        // 生成 token，并存入 redis（带过期时间）
        String token = userVO.getPhone() + "-" + SbUtil.getTokenStr();
        redisTemplate.opsForValue().set(SbUtil.loginRedisKey(token), JSON.toJSONString(userVO), ServerNameConstants.AUTH_KEY_EXPIRED_TIME);
        return token;
    }

    @Override
    public String loginByPassword(String phone, String password) {
        // 校验电话号码
        if (Boolean.FALSE.equals(SbUtil.checkPhone(phone))) {
            throw new SendSmsAuthException("请正确输入电话号码！");
        }

        // 是否注册
        User user = userService.lambdaQuery()
                .eq(User::getPhone, phone)
                .one();
        if (Objects.isNull(user)) {
            throw new LoginAuthException("电话号码不存在，请注册！");
        }

        // 校验密码
        if (Boolean.FALSE.equals(user.passwordEqual(password))) {
            throw new LoginAuthException("密码不正确，请重新输入！");
        }

        UserVO userVO = userConverter.converterToVo(user);
        // 存入 是否是商户字段
        MerchantFeignInfoVO merchantInfo = merchantFeignClient.infoByUserId(user.getId());
        if (Objects.nonNull(merchantInfo) && MerchantStatusEnum.VALIDITY.equals(merchantInfo.getStatus())) {
            userVO.setMerchant(1);
            userVO.setMerchantId(merchantInfo.getId());
        } else {
            userVO.setMerchant(0);
        }

        // 返回 token
        return createTokenAndSaveRedis(userVO);
    }
}
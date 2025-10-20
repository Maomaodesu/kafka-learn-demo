package cn.j3code.other.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.RandomUtil;
import cn.j3code.common.config.TxCosConfig;
import cn.j3code.config.exception.SysException;
import cn.j3code.config.util.SecurityUtil;
import cn.j3code.config.util.SnowFlakeUtil;
import cn.j3code.config.vo.feign.coupon.CouponCreateRequest;
import cn.j3code.other.po.UrlKey;
import cn.j3code.other.service.FileService;
import cn.j3code.other.service.UrlKeyService;
import cn.j3code.other.util.COSClientUtil;
import cn.j3code.other.util.CouponCreateUtil;
import com.alibaba.fastjson.JSON;
import com.alipay.service.schema.util.StringUtil;
import com.qcloud.cos.model.PutObjectRequest;
import com.qcloud.cos.model.PutObjectResult;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/**
 * @author J3
 * @package cn.j3code.other.service.impl
 * @createTime 2023/7/14 - 17:09
 * @description
 */
@Slf4j
@AllArgsConstructor
@Service
public class FileServiceImpl implements FileService {

    /**
     * 允许上传的图片类型
     */
    public static final Set<String> IMG_TYPE = Set.of("jpg", "jpeg", "png", "gif");

    /**
     * 腾讯 cos 配置
     */
    private final TxCosConfig txCosConfig;
    private final UrlKeyService urlKeyService;

    /**
     * 图片上传
     *
     * @param file
     * @return
     */
    @Override
    public String imageUpload(MultipartFile file) {
        // 文件名称
        String newFileName = getNewFileName(file);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String format = formatter.format(LocalDate.now());
        // key = /用户id/年月日/文件
        String key = SecurityUtil.getUserId() + "/" + format + "/" + newFileName;

        String prefix = newFileName.substring(0, newFileName.lastIndexOf(".") - 1);
        String suffix = newFileName.substring(newFileName.lastIndexOf(".") + 1);
        File tempFile = null;
        File rename = null;
        try {
            // 生成临时文件
            tempFile = File.createTempFile(prefix, "." + suffix);
            file.transferTo(tempFile);
            // 重命名文件
            rename = FileUtil.rename(tempFile, newFileName, true, true);
            // 上传
            upload(new FileInputStream(rename), key);
        } catch (Exception e) {
            log.error("imageUpload-error:", e);
        } finally {
            if (Objects.nonNull(tempFile)) {
                FileUtil.del(tempFile);
            }
            if (Objects.nonNull(rename)) {
                FileUtil.del(rename);
            }
        }
        // 返回访问链接
        return initUrl(key);
    }

    @Override
    public String couponImageCreate(CouponCreateRequest request) {
        CouponCreateUtil.FillData fillData = new CouponCreateUtil.FillData();
        fillData.setMerchantName(request.getMerchantName());
        fillData.setMerchantAvatarUrl(request.getMerchantAvatarUrl());
        fillData.setCommodityName(request.getCommodityName());
        fillData.setMoney(request.getMoney());
        fillData.setEndTime(request.getEndTime());
        fillData.setAcquireUrl(request.getAcquireUrl());
        BufferedImage bufferedImage = CouponCreateUtil.createCoupon(fillData);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String format = formatter.format(LocalDate.now());
        // key = /用户id/年月日/文件
        String key = request.getUserId() + "/" + format + "/" + UUID.randomUUID().toString().replace("-", "") + ".png";

        // 上传
        ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
        try {
            ImageIO.write(bufferedImage, "png", arrayOutputStream);
        } catch (IOException e) {
            log.error("写入图片出错：", e);
            return "";
        }
        upload(new ByteArrayInputStream(arrayOutputStream.toByteArray()), key);

        return initUrl(key);
    }

    /**
     * 初始化图片文件访问 url（本地url和第三方url）
     *
     * @param key 路径
     * @return
     */
    private String initUrl(String key) {
        // 组装第三方 url
        String imageUrl = txCosConfig.getDomain() + "/" + key;

        // 保存 url 到 数据库
        UrlKey urlKey = new UrlKey()
                .setUrl(imageUrl)
                .setKey(RandomUtil.randomString(16) + RandomUtil.randomString(16) + RandomUtil.randomString(16))
                .setUserId(SecurityUtil.getUserId());

        // 保存成功，返回本地中转的 url 出去
        boolean save = Boolean.FALSE;
        try {
            save = urlKeyService.save(urlKey);
        } catch (Exception e) {
        }

        if (save) {
            //return CallbackUrlConstants.IMAGE_OPEN_URL + urlKey.getKey();
        }
        // 保存失败，直接把第三方 url 返回给用户
        return imageUrl;
    }

    /**
     * 文件上传到第三方
     *
     * @param fileStream 文件流
     * @param path       路径
     */
    private void upload(InputStream fileStream, String path) {
        PutObjectResult putObjectResult = COSClientUtil.getCosClient(txCosConfig)
                .putObject(new PutObjectRequest(txCosConfig.getBucketName(), path, fileStream, null));
        log.info("upload-result:{}", JSON.toJSONString(putObjectResult));
    }

    /**
     * 生成一个新文件名称
     * 会校验文件名称和类型
     *
     * @param file 文件
     * @return
     */
    private String getNewFileName(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if (StringUtil.isEmpty(originalFilename)) {
            throw new SysException("文件名称获取失败！");
        }
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));

        if (!IMG_TYPE.contains(suffix.substring(1))) {
            throw new SysException(String.format("仅允许上传这些类型图片：%s", JSON.toJSONString(IMG_TYPE)));
        }

        return RandomUtil.randomString(8) + SnowFlakeUtil.getId() + suffix;
    }
}

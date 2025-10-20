package cn.j3code.merchant.service.impl;

import cn.j3code.config.request.UserCommodityRequest;
import cn.j3code.merchant.mapper.UserCommodityMapper;
import cn.j3code.merchant.po.UserCommodity;
import cn.j3code.merchant.service.UserCommodityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author J3code
 * @description 针对表【sb_user_commodity】的数据库操作Service实现
 * @createDate 2023-07-21 22:31:56
 */
@Service
public class UserCommodityServiceImpl extends ServiceImpl<UserCommodityMapper, UserCommodity>
        implements UserCommodityService {

    @Override
    public void addUserCommodityInfo(UserCommodityRequest request) {
        UserCommodity userCommodity = new UserCommodity();
        userCommodity.setUserId(request.getUserId());
        userCommodity.setMerchantId(request.getMerchantId());
        userCommodity.setCommodityId(request.getCommodityId());
        userCommodity.setMoney(request.getMoney());
        save(userCommodity);
    }
}





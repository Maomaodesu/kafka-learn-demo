package cn.j3code.merchant.service;

import cn.j3code.config.request.UserCommodityRequest;
import cn.j3code.merchant.po.UserCommodity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author J3code
* @description 针对表【sb_user_commodity】的数据库操作Service
* @createDate 2023-07-21 22:31:56
*/
public interface UserCommodityService extends IService<UserCommodity> {

    void addUserCommodityInfo(UserCommodityRequest request);
}

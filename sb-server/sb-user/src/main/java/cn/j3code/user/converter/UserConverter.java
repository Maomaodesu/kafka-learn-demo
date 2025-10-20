package cn.j3code.user.converter;

import cn.j3code.user.api.v1.request.UpdateUserRequest;
import cn.j3code.user.api.v1.vo.UserVO;
import cn.j3code.user.po.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.converter
 * @createTime 2023/7/2 - 11:49
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface UserConverter {

    UserVO converter(User user);

    cn.j3code.config.vo.feign.user.UserVO converterToVo(User user);

    User converter(UpdateUserRequest request);

    List<cn.j3code.config.vo.feign.user.UserVO> converterPoToFeignList(List<User> userList);
}

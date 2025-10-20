package cn.j3code.community.converter;

import cn.j3code.community.api.v1.vo.FollowUserInfoVO;
import cn.j3code.community.po.UserFollow;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author J3
 * @package cn.j3code.community.converter
 * @createTime 2023/9/4 - 14:57
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface FollowConverter {
}

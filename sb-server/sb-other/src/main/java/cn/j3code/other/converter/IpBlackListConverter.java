package cn.j3code.other.converter;

import cn.j3code.other.api.v1.vo.IpBlackListVO;
import cn.j3code.other.po.IpBlackList;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.converter
 * @createTime 2023/7/2 - 11:49
 * @description
 */
@Mapper(componentModel = "spring", typeConversionPolicy = ReportingPolicy.ERROR)//交给spring管理
public interface IpBlackListConverter {
    IpBlackListVO converter(IpBlackList ipBlackList);
}

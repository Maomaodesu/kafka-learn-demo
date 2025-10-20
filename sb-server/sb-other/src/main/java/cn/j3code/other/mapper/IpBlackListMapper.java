package cn.j3code.other.mapper;

import cn.j3code.other.po.IpBlackList;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * @Entity cn.j3code.other.po.IpBlackList
 */
public interface IpBlackListMapper extends BaseMapper<IpBlackList> {

    List<String> getIpList();

}





package cn.j3code.other.service;

import cn.j3code.other.api.v1.request.IpBlackListQuery;
import cn.j3code.other.api.v1.vo.IpBlackListVO;
import cn.j3code.other.po.IpBlackList;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface IpBlackListService extends IService<IpBlackList> {

    IPage<IpBlackListVO> page(IpBlackListQuery query);

    void recordIp(String ip);

    void checkIpBlackList();

    void addIp(String ip);

    void removeIp(String ip);

    void refresh();

}

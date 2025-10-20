package cn.j3code.other.api.v1.controller.admin;

import cn.j3code.common.annotation.ResponseResult;
import cn.j3code.config.constant.UrlPrefixConstants;
import cn.j3code.other.api.v1.request.IpBlackListQuery;
import cn.j3code.other.api.v1.vo.IpBlackListVO;
import cn.j3code.other.service.IpBlackListService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author J3
 * @folder 管理员端/ip黑名单接口
 * @package cn.j3code.other.api.v1.controller
 * @createTime 2023/7/11 - 16:09
 * @description
 */
@Slf4j
@ResponseResult
@AllArgsConstructor
@RestController
@RequestMapping(UrlPrefixConstants.ADMIN_V1 + "/ipBlackList")
public class AdminIpBlackListController {

    private final IpBlackListService ipBlackListService;


    /**
     * page列表
     * @param query
     * @response {@link com.baomidou.mybatisplus.extension.plugins.pagination.Page<IpBlackListVO>}
     * @return
     */
    @GetMapping("/page")
    public IPage<IpBlackListVO> page(IpBlackListQuery query){
        return ipBlackListService.page(query);
    }

    /**
     * 手动添加 ip 黑名单
     * @param ip
     */
    @GetMapping("/addIp")
    public void addIp(@RequestParam("ip") String ip) {
        ipBlackListService.addIp(ip);
    }

    /**
     * 移除 ip 黑名单
     * @param ip
     */
    @GetMapping("/removeIp")
    public void removeIp(@RequestParam("ip") String ip) {
        ipBlackListService.removeIp(ip);
    }

    /**
     * 刷新 ip 黑名单
     * 将数据库 ip 全量刷新到 redis 中
     */
    @GetMapping("/refresh")
    public void refresh() {
        ipBlackListService.refresh();
    }

}

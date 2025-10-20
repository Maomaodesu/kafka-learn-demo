package cn.j3code.other.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.file.FileReader;
import cn.hutool.core.io.file.FileWriter;
import cn.j3code.config.util.SbUtil;
import cn.j3code.other.api.v1.request.IpBlackListQuery;
import cn.j3code.other.api.v1.vo.IpBlackListVO;
import cn.j3code.other.converter.IpBlackListConverter;
import cn.j3code.other.mapper.IpBlackListMapper;
import cn.j3code.other.po.IpBlackList;
import cn.j3code.other.service.IpBlackListService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 *
 */
@Slf4j
@AllArgsConstructor
@Service
public class IpBlackListServiceImpl extends ServiceImpl<IpBlackListMapper, IpBlackList>
        implements IpBlackListService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final IpBlackListConverter ipBlackListConverter;

    @Override
    public IPage<IpBlackListVO> page(IpBlackListQuery query) {
        Page<IpBlackList> page = lambdaQuery()
                .like(Objects.nonNull(query.getIp()), IpBlackList::getIp, query.getIp())
                .ge(Objects.nonNull(query.getStartDate()), IpBlackList::getCreateTime, query.getStartDate())
                .le(Objects.nonNull(query.getEndDate()), IpBlackList::getCreateTime, query.getEndDate())
                .page(new Page<>(query.getCurrent(), query.getSize()));
        return page.convert(ipBlackListConverter::converter);
    }

    @Override
    public void recordIp(String ip) {
        /**
         * 这里使用线程池执行逻辑，因为每个请求都会走这个逻辑，
         * 所以为了不影响主流程，这里使用异步
         */

        ResourcePatternResolver resourcePatternResolver = new PathMatchingResourcePatternResolver();
        Resource resource = resourcePatternResolver.getResource("ip-log.txt");

        FileWriter fileWriter = null;
        try {
            fileWriter = FileWriter.create(new File(resource.getURL().getFile()));
        } catch (IOException e) {
            log.error("记录 IP 时，记录文件不存在！");
            return;
        }
        fileWriter.appendLines(List.of(ip));
    }

    /**
     * 5 分钟一个定时任务，ip 出现 60 次以上，封禁
     */
    @Override
    public void checkIpBlackList() {
        ResourcePatternResolver resourcePatternResolver = new PathMatchingResourcePatternResolver();
        Resource resource = resourcePatternResolver.getResource("ip-log.txt");

        List<String> ipList = new ArrayList<>();
        try {
            // 读取文件中的 ip
            FileReader fileReader = FileReader.create(new File(resource.getURL().getFile()));
            ipList = fileReader.readLines();
            // 清空文件 ip
            FileWriter fileWriter = FileWriter.create(new File(resource.getURL().getFile()));
            fileWriter.write("");
        } catch (IOException e) {
            log.error("定时任务检查记录 IP 时，记录文件不存在！");
            return;
        }

        ipList.stream().collect(Collectors.groupingBy(item -> item)).forEach((ip, list) -> {
            if (list.size() > 200) {

                if (lambdaQuery().eq(IpBlackList::getIp, ip).count() <= 0) {
                    // ip 五分钟内，出现了 100 次，封禁
                    save(new IpBlackList().setIp(ip));
                }
                // 添加到 redis 中
                redisTemplate.opsForSet().add(SbUtil.getIpBlacklistKey(), ip);
            }
        });
    }

    @Override
    public void addIp(String ip) {
        if (lambdaQuery().eq(IpBlackList::getIp, ip).count() <= 0) {
            // ip 五分钟内，出现了 60 次，封禁
            save(new IpBlackList().setIp(ip));
        }
        // 添加到 redis 中
        redisTemplate.opsForSet().add(SbUtil.getIpBlacklistKey(), ip);
    }

    @Override
    public void removeIp(String ip) {
        lambdaUpdate()
                .eq(IpBlackList::getIp, ip)
                .remove();

        // 移除 redis
        redisTemplate.opsForSet().remove(SbUtil.getIpBlacklistKey(), ip);
    }

    @Override
    public void refresh() {
        // 获取数据库中所有的黑名单 ip
        List<String> ipList = getBaseMapper().getIpList();

        // 清空 redis ip
        redisTemplate.delete(SbUtil.getIpBlacklistKey());

        // 覆盖到 redis 中
        CollUtil.split(ipList, 50).forEach(list -> {
            redisTemplate.opsForSet().add(SbUtil.getIpBlacklistKey(), list);
        });
    }
}





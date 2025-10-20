package cn.j3code.other.service.impl;

import cn.j3code.config.enums.SysExceptionEnum;
import cn.j3code.config.exception.SysException;
import cn.j3code.other.mapper.UrlKeyMapper;
import cn.j3code.other.po.UrlKey;
import cn.j3code.other.service.UrlKeyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * @author J3code
 * @description 针对表【sb_url_key】的数据库操作Service实现
 * @createDate 2023-07-16 13:38:20
 */
@Service
public class UrlKeyServiceImpl extends ServiceImpl<UrlKeyMapper, UrlKey>
        implements UrlKeyService {

    @Override
    public UrlKey oneByKey(String key) {
        UrlKey urlKey = lambdaQuery().eq(UrlKey::getKey, key).one();
        if (Objects.isNull(urlKey)) {
            throw new SysException(SysExceptionEnum.NOT_DATA_ERROR);
        }
        return urlKey;
    }
}





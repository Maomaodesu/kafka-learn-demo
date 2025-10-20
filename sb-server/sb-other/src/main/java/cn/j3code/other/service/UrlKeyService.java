package cn.j3code.other.service;

import cn.j3code.other.po.UrlKey;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author J3code
* @description 针对表【sb_url_key】的数据库操作Service
* @createDate 2023-07-16 13:38:20
*/
public interface UrlKeyService extends IService<UrlKey> {
    UrlKey oneByKey(String key);
}

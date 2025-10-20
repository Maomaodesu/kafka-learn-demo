package cn.j3code.feignapi.request;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feignapi.request
 * @createTime 2023/6/11 - 10:56
 * @description
 */
@Data
@Accessors(chain = true)
public class GetTokenRequest{
    private String appid;
    private String secret;
}

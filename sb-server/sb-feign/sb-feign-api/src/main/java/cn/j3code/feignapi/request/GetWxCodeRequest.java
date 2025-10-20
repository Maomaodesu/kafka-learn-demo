package cn.j3code.feignapi.request;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feignapi.request
 * @createTime 2023/6/11 - 11:12
 * @description
 */
@Data
@Accessors(chain = true)
public class GetWxCodeRequest {
    private String token;

    private String scene;
}

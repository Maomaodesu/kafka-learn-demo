package cn.j3code.feignapi.dto;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feignapi.dto
 * @createTime 2023/6/11 - 10:56
 * @description
 */
@Data
@Accessors(chain = true)
public class GetTokenDTO {
    private String accessToken;
    private Integer expiresIn;
}

package cn.j3code.feignapi.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.InputStream;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feignapi.dto
 * @createTime 2023/6/11 - 11:12
 * @description
 */
@Data
@Accessors(chain = true)
public class WxCodeDTO {
    private InputStream buffer;
    private String wxCode;
}

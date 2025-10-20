package cn.j3code.user.api.v1.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.api.v1.vo
 * @createTime 2023/6/11 - 14:24
 * @description
 */
@Data
@Accessors(chain = true)
public class WxCodeVO {
    /**
     * 图片，base64
     */
    private String wxCode;

    /**
     * 认证 key
     */
    private String scene;
}

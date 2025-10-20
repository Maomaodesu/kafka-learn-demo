package cn.j3code.user.api.v1.request;

import lombok.Data;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.api.v1.request
 * @createTime 2023/6/10 - 11:18
 * @description
 */
@Data
public class TestRequest {

    private String code;
    private String scene;
    private String avatarUrl;
    private String nickName;
}

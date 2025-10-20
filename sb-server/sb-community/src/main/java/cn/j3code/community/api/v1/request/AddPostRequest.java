package cn.j3code.community.api.v1.request;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.community.api.v1.vo
 * @createTime 2023/8/13 - 17:56
 * @description
 */
@Data
public class AddPostRequest {

    /**
     * 内容
     */
    @NotBlank(message = "内容不为空！")
    private String content;

    /**
     * 图片列表
     */
    private String[] imgUrlList;

}

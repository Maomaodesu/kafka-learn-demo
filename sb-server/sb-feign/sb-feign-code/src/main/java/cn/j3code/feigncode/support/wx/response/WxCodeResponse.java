package cn.j3code.feigncode.support.wx.response;

import cn.j3code.feigncode.support.wx.Response;
import lombok.Data;

import java.io.InputStream;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.feigncode.support.wx.response
 * @createTime 2023/6/11 - 11:01
 * @description
 */
@Data
public class WxCodeResponse extends Response {
    private InputStream buffer;
}

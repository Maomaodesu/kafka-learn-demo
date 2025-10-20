package cn.j3code.common.annotation;

import java.lang.annotation.*;

/**
 * @author J3
 * @package cn.j3code.common.annotation
 * @createTime 2023/8/3 - 10:23
 * @description 该接口用于标注，需要商户角色才可访问 api（多用于非 merchant 服务，因为 merchant 服务中的接口基本都是要商户角色才可访问）
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@Documented
public @interface MerchantRole {
}

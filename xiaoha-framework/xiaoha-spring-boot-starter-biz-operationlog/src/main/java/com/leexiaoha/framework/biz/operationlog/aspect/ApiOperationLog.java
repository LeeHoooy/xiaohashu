package com.leexiaoha.framework.biz.operationlog.aspect;

import java.lang.annotation.*;

/**
 * @author: leehoooy
 * @date: 2026/10/31 12:17
 * @description:
 */

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface ApiOperationLog {
    /**
     * API 功能描述
     *
     * @return
     */
    String description() default "";
    //它定义了一个注解属性：
    //- 属性名称：description
    //- 属性类型：String
    //- 默认值：空字符串
    //以后使用注解时，就可以传入描述信息
}

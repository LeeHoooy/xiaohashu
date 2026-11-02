package com.leexiaoha.framework.biz.context.config;

import com.leexiaoha.framework.biz.context.filter.HeaderUserId2ContextFilter;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

/**
 * @author: leehoooy
 * @create: 2026/11/2 21:06
 * @description:
 **/
@AutoConfiguration
public class ContextAutoConfiguration {
    @Bean
    public FilterRegistrationBean<HeaderUserId2ContextFilter>
    headerUserId2ContextFilterRegistrationBean() {

        HeaderUserId2ContextFilter filter =
                new HeaderUserId2ContextFilter();

        FilterRegistrationBean<HeaderUserId2ContextFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.addUrlPatterns("/*");

        return registration;
    }
}

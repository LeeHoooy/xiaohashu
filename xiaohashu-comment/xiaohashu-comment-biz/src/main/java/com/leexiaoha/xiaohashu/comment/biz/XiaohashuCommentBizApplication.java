package com.leexiaoha.xiaohashu.comment.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.retry.annotation.EnableRetry;

/**
 * @author: leehoooy
 * @create: 2026/11/12 14:21
 * @description:
 **/
@SpringBootApplication
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
@EnableRetry // 启用 Spring Retry
@MapperScan("com.leexiaoha.xiaohashu.comment.biz.domain.mapper")
public class XiaohashuCommentBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuCommentBizApplication.class, args);
    }

}

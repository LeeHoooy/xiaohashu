package com.leexiaoha.xiaohashu.user.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: leehoooy
 * @create: 2026/11/3 16:37
 * @description:
 **/
@SpringBootApplication
@MapperScan("com.leexiaoha.xiaohashu.user.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
public class XiaohashuUserBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuUserBizApplication.class, args);
    }

}

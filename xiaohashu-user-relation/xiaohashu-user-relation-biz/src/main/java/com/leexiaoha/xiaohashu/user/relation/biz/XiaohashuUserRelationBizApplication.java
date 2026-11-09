package com.leexiaoha.xiaohashu.user.relation.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: leehoooy
 * @create: 2026/11/6 11:25
 * @description:
 **/
@SpringBootApplication
@MapperScan("com.leexiaoha.xiaohashu.user.relation.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
public class XiaohashuUserRelationBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuUserRelationBizApplication.class, args);
    }

}

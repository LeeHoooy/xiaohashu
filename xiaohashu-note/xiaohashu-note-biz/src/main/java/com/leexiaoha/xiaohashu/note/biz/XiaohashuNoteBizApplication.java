package com.leexiaoha.xiaohashu.note.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: leehoooy
 * @create: 2026/11/4 20:29
 * @description:
 **/
@SpringBootApplication
@MapperScan("com.leexiaoha.xiaohashu.note.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
public class XiaohashuNoteBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuNoteBizApplication.class, args);
    }

}

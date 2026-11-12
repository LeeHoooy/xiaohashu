package com.leexiaoha.xiaohashu.data.align;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: leehoooy
 * @create: 2026/11/10 15:25
 * @description:
 **/
@SpringBootApplication
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
@MapperScan("com.leexiaoha.xiaohashu.data.align.domain.mapper")
public class XiaohashuDataAlignApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuDataAlignApplication.class, args);
    }

}

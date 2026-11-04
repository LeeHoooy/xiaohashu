package com.leexiaoha.xiaohashu.kv.biz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author: leehoooy
 * @create: 2026/11/4 14:26
 * @description:
 **/
@SpringBootApplication
@EnableFeignClients(basePackages = "com.leexiaoha.xiaohashu")
public class XiaohashuKVBizApplication {
    public static void main(String[] args) {
        SpringApplication.run(XiaohashuKVBizApplication.class, args);
    }

}

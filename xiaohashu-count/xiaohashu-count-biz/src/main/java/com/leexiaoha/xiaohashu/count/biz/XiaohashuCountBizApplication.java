package com.leexiaoha.xiaohashu.count.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author: leehoooy
 * @create: 2026/11/9 11:05
 * @description:
 **/

@SpringBootApplication
@MapperScan("com.leexiaoha.xiaohashu.count.biz.domain.mapper")
public class XiaohashuCountBizApplication {
    public static void main(String[] args) {
        SpringApplication.run(XiaohashuCountBizApplication.class, args);
    }
}

package com.leexiaoha.xiaohashu.search.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @author: leehoooy
 * @create: 2026/11/11 16:31
 * @description:
 **/
@SpringBootApplication
@MapperScan("com.leexiaoha.xiaohashu.search.biz.domain.mapper")
@EnableScheduling
public class XiaohashuSearchBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaohashuSearchBizApplication.class, args);
    }

}

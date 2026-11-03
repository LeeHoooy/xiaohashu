package com.leexiaoha.xiaohashu.oss.biz.factory;

import com.leexiaoha.xiaohashu.oss.biz.strategy.FileStrategy;
import com.leexiaoha.xiaohashu.oss.biz.strategy.impl.AliyunOSSFileStrategy;
import com.leexiaoha.xiaohashu.oss.biz.strategy.impl.MinioFileStrategy;
import com.leexiaoha.xiaohashu.oss.biz.strategy.impl.QiniuyunFileStrategy;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * @author: leehoooy
 * @create: 2026/11/3 10:25
 * @description: 文件存储策略工厂，支持配置动态刷新
 **/
@Component
@RefreshScope
@Slf4j
public class FileStrategyFactory {

    @Value("${storage.type}")
    private String strategyType;

    @Bean
    @RefreshScope
    public FileStrategy getFileStrategy() {
        log.info("创建 FileStrategy，storage.type={}", strategyType);
        if (StringUtils.equals(strategyType, "minio")) {
            return new MinioFileStrategy();
        } else if (StringUtils.equals(strategyType, "aliyun")) {
            return new AliyunOSSFileStrategy();
        } else if (StringUtils.equals(strategyType, "qiniuyun")) {
            return new QiniuyunFileStrategy();
        }
        throw new IllegalArgumentException("不可用的存储类型");
    }
}

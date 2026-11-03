package com.leexiaoha.xiaohashu.oss.biz.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author: leehoooy
 * @create: 2026/11/3 11:37
 * @description: 七牛云 OSS 配置属性
 **/
@ConfigurationProperties(prefix = "storage.qiniuyun-oss")
@Component
@Data
public class QiniuyunOSSProperties {
    private String endpoint;
    private String accessKey;
    private String secretKey;
}

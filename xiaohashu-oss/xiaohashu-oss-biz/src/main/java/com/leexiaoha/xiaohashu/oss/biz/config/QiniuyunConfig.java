package com.leexiaoha.xiaohashu.oss.biz.config;



import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.util.Auth;
import jakarta.annotation.Resource;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/**
 * @author: leehoooy
 * @create: 2026/11/3 11:39
 * @description:
 **/
@Configuration
@ConditionalOnProperty(name = "storage.type", havingValue = "qiniuyun")
public class QiniuyunConfig {

    @Resource
    private QiniuyunOSSProperties qiniuyunOSSProperties;

    /**
     * 构建 七牛云 OSS 客户端
     *
     * @return
     */
    @Bean
    public UploadManager qiniuyunUploadManager() {
        com.qiniu.storage.Configuration cfg = com.qiniu.storage.Configuration.create(Region.autoRegion());
        cfg.resumableUploadAPIVersion = com.qiniu.storage.Configuration.ResumableUploadAPIVersion.V2;// 指定分片上传版本
        return new UploadManager(cfg);
    }

    /**
     * 构建七牛云认证对象
     */
    @Bean
    public Auth qiniuyunAuth() {
        return Auth.create(
                qiniuyunOSSProperties.getAccessKey(),
                qiniuyunOSSProperties.getSecretKey()
        );
    }
}

package com.leexiaoha.xiaohashu.oss.biz.strategy.impl;

import com.alibaba.nacos.shaded.com.google.gson.Gson;
import com.leexiaoha.xiaohashu.oss.biz.config.QiniuyunOSSProperties;
import com.leexiaoha.xiaohashu.oss.biz.strategy.FileStrategy;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.UUID;

/**
 * @author: leehoooy
 * @create: 2026/11/3 10:22
 * @description:
 **/
@Slf4j
public class QiniuyunFileStrategy implements FileStrategy {

    @Resource
    private QiniuyunOSSProperties qiniuyunOSSProperties;

    @Resource
    private UploadManager QiqiuyunUploadManager;

    @Resource
    private Auth QiniuyunAuth;

    @Override
    @SneakyThrows
    public String uploadFile(MultipartFile file, String bucketName) {

        log.info("## 上传文件至七牛云 ...");

        // 1. 判断文件是否为空
        if (file == null || file.isEmpty()) {
            log.error("==> 上传文件异常：文件大小为空 ...");
            throw new RuntimeException("文件大小不能为空");
        }

        // 2. 获取文件原始名称
        String originalFileName = file.getOriginalFilename();

        // 3. 获取文件 Content-Type
        String contentType = file.getContentType();

        // 4. 获取文件后缀
        String suffix = "";
        if (originalFileName != null) {
            int index = originalFileName.lastIndexOf(".");
            if (index > 0 && index < originalFileName.length() - 1) {
                suffix = originalFileName.substring(index);
            }
        }

        // 5. 使用 UUID 生成唯一文件名称
        String key = UUID.randomUUID().toString().replace("-", "") + suffix;

        log.info("==> 开始上传文件至七牛云, Key: {}", key);

        // 6. 生成七牛云上传凭证
        String upToken = QiniuyunAuth.uploadToken(bucketName);

        // 7. 上传文件至七牛云
        try (InputStream inputStream = file.getInputStream()) {

            Response response = QiqiuyunUploadManager.put(
                    inputStream,
                    file.getSize(),
                    key,
                    upToken,
                    null,
                    contentType,
                    true
            );

            // 8. 解析上传结果
            DefaultPutRet putRet =
                    new Gson().fromJson(response.bodyString(), DefaultPutRet.class);

            // 9. 获取七牛云返回的文件 Key
            String uploadedKey = putRet.key;

            // 10. 拼接文件访问地址
            String domain = qiniuyunOSSProperties.getEndpoint();
            if (domain == null || domain.isBlank()) {
                throw new IllegalStateException("七牛云访问域名未配置");
            }

            String url = domain.replaceAll("/+$", "") + "/" + uploadedKey;

            log.info("==> 上传文件至七牛云成功，访问路径: {}", url);

            return url;

        } catch (QiniuException e) {
            log.error("==> 七牛云文件上传失败", e);
            throw new RuntimeException("七牛云文件上传失败", e);
        }
    }
}


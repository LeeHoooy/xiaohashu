package com.leexiaoha.xiaohashu.oss.biz.service.impl;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.oss.biz.service.FileService;
import com.leexiaoha.xiaohashu.oss.biz.strategy.FileStrategy;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author: leehoooy
 * @create: 2026/11/3 10:28
 * @description:
 **/
@Service
@Slf4j
public class FileServiceImpl implements FileService {

    @Resource
    private FileStrategy fileStrategy;

    private static final String BUCKET_NAME = "xiaohashu-lee";
    @Override
    public Response<?> uploadFile(MultipartFile file) {
        // 上传文件
        String url = fileStrategy.uploadFile(file, BUCKET_NAME);

        return Response.success(url);
    }
}

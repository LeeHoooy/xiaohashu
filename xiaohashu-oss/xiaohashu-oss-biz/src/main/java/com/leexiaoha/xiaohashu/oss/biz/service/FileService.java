package com.leexiaoha.xiaohashu.oss.biz.service;

import com.leexiaoha.framework.common.response.Response;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author: leehoooy
 * @create: 2026/11/3 10:28
 * @description:
 **/
public interface FileService {
    /**
     * 上传文件
     *
     * @param file
     * @return
     */
    Response<?> uploadFile(MultipartFile file);
}

package com.leexiaoha.xiaohashu.oss.biz.controller;

import com.leexiaoha.framework.biz.operationlog.aspect.ApiOperationLog;
import com.leexiaoha.framework.common.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: leehoooy
 * @create: 2026/11/3 22:27
 * @description:  Feign 测试接口
 **/
@RestController
@RequestMapping("/file")
@Slf4j
public class TestFeignController {

    @PostMapping(value = "/test")
    @ApiOperationLog(description = "Feign 测试接口")
    public Response<?> test() {
        return Response.success();
    }

}

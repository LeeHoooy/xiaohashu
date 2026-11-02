package com.leexiaoha.xiaohashu.auth.controller;

import com.leexiaoha.xiaohashu.auth.alarm.AlarmInterface;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: leehoooy
 * @create: 2026/11/2 11:27
 * @description:
 **/
@RestController
@RefreshScope
@Slf4j
public class TestController {

    @Value("${rate-limit.api.limit}")
    private Integer limit;

    @Resource
    private AlarmInterface alarm;

    @GetMapping("/test")
    public String test() {
        return "当前限流阈值为: " + limit;
    }

    @GetMapping("/alarm")
    public String sendAlarm() {
        boolean success = alarm.send("系统出错啦，犬小哈这个月绩效没了，速度上线解决问题！");
        return success ? "alarm success" : "alarm failed";
    }

}

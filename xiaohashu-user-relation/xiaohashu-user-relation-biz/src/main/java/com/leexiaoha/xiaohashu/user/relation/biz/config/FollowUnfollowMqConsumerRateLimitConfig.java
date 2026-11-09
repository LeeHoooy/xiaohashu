package com.leexiaoha.xiaohashu.user.relation.biz.config;

import com.google.common.util.concurrent.RateLimiter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author: leehoooy
 * @create: 2026/11/6 16:40
 * @description: 关注、取关消费者令牌桶配置类
 **/
@Configuration
@RefreshScope
public class FollowUnfollowMqConsumerRateLimitConfig {

    @Value("${mq-consumer.follow-unfollow.rate-limit}")
    private double rateLimit;

    @Bean
    @RefreshScope
    public RateLimiter rateLimiter() {
        // 每秒创建 5000 个令牌
        return RateLimiter.create(rateLimit);
    }
}

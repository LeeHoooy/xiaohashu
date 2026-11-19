package com.leexiaoha.xiaohashu.gateway.filter;

import cn.dev33.satoken.reactor.context.SaReactorSyncHolder;
import cn.dev33.satoken.stp.StpUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * @author: leehoooy
 * @create: 2026/11/2 19:41
 * @description: 转发请求时，将用户 ID 添加到 Header 请求头中，透传给下游服务
 **/
@Component
@Slf4j
@Order(-90)
public class AddUserId2HeaderFilter implements GlobalFilter {

    /**
     * 请求头中，用户 ID 的键
     */
    private static final String HEADER_USER_ID = "userId";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("==================> TokenConvertFilter");

        // 用户 ID
        Long userId = null;
        try {
            /*
             * exchange 是本次请求。
             *
             * StpUtil 获取用户身份时，读取的是当前线程中的 Sa-Token 请求上下文，
             * 不会自动使用本方法传入的 exchange。
             *
             * 网关处理请求时可能切换、复用线程，线程中的上下文可能为空，
             * 也可能保留旧请求的信息，因此这里必须先绑定本次请求，
             * 确保后面从本次请求的 Token 中获取用户身份。
             */
            // 在当前执行线程中，绑定本次请求的上下文
            SaReactorSyncHolder.setContext(exchange);
            // 从上面绑定的本次请求中读取 Token，获取对应的登录用户 ID。
            // 从本次请求中获取登录用户 ID
            userId = StpUtil.getLoginIdAsLong();
        } catch (Exception e) {
            // 若没有登录，则直接放行
            return chain.filter(exchange);
        } finally {
            // 清理当前线程的上下文，避免线程复用时残留身份
            SaReactorSyncHolder.clearContext();
        }
        log.info("## 当前登录的用户 ID: {}", userId);
        Long finalUserId = userId;
        ServerWebExchange newExchange = exchange.mutate()
                .request(builder -> builder.header(HEADER_USER_ID, String.valueOf(finalUserId))) // 将用户 ID 设置到请求头中
                .build();
        return chain.filter(newExchange);
    }
}

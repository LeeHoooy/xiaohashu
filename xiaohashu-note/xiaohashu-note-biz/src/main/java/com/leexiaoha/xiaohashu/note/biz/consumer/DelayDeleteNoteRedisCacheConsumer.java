package com.leexiaoha.xiaohashu.note.biz.consumer;

import com.leexiaoha.framework.common.utils.JsonUtils;
import com.leexiaoha.xiaohashu.note.biz.constant.MQConstants;
import com.leexiaoha.xiaohashu.note.biz.constant.RedisKeyConstants;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * @author: leehoooy
 * @create: 2026/11/6 10:06
 * @description: 延时删除 Redis 笔记缓存
 **/
@Component
@Slf4j
@RocketMQMessageListener(consumerGroup = "xiaohashu_group_" + MQConstants.TOPIC_DELAY_DELETE_NOTE_REDIS_CACHE, // Group
        topic = MQConstants.TOPIC_DELAY_DELETE_NOTE_REDIS_CACHE // 消费的主题 Topic
)
public class DelayDeleteNoteRedisCacheConsumer implements RocketMQListener<String> {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    @Override
    public void onMessage(String body) {
        try {
            List<Long> noteIdAndUserId = JsonUtils.parseList(body, Long.class);

            Long noteId = noteIdAndUserId.get(0);
            Long userId = noteIdAndUserId.get(1);

            log.info(
                    "## 延迟消息消费成功, noteId: {}, userId: {}",
                    noteId, userId
            );

            // 删除笔记详情缓存
            String noteDetailRedisKey =
                    RedisKeyConstants.buildNoteDetailKey(noteId);

            // 注意：这里使用 userId
            String publishedNoteListRedisKey =
                    RedisKeyConstants.buildPublishedNoteListKey(userId);

            redisTemplate.delete(
                    Arrays.asList(noteDetailRedisKey, publishedNoteListRedisKey)
            );
        } catch (Exception e) {
            log.error("## 延迟删除笔记缓存失败", e);
        }
    }
}

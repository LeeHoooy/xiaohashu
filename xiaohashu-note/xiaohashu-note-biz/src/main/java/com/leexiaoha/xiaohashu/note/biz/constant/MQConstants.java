package com.leexiaoha.xiaohashu.note.biz.constant;

/**
 * @author: leehoooy
 * @create: 2026/11/5 16:28
 * @description:
 **/
public interface MQConstants {
    /**
     * Topic 主题：删除笔记本地缓存
     */
    String TOPIC_DELETE_NOTE_LOCAL_CACHE = "DeleteNoteLocalCacheTopic";

    /**
     * Topic 主题：延迟双删 Redis 笔记缓存
     */
    String TOPIC_DELAY_DELETE_NOTE_REDIS_CACHE = "DelayDeleteNoteRedisCacheTopic";

}

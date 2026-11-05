package com.leexiaoha.xiaohashu.note.biz.constant;

/**
 * @author: leehoooy
 * @create: 2026/11/5 12:52
 * @description:
 **/
public class RedisKeyConstants {
    /**
     * 笔记详情 KEY 前缀
     */
    public static final String NOTE_DETAIL_KEY = "note:detail:";


    /**
     * 构建完整的笔记详情 KEY
     * @param noteId
     * @return
     */
    public static String buildNoteDetailKey(Long noteId) {
        return NOTE_DETAIL_KEY + noteId;
    }

}

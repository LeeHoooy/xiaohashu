package com.leexiaoha.xiaohashu.kv.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.kv.dto.req.BatchAddCommentContentReqDTO;

/**
 * @author: leehoooy
 * @create: 2026/11/12 15:15
 * @description: 评论内容存储业务
 **/
public interface CommentContentService {
    /**
     * 批量添加评论内容
     * @param batchAddCommentContentReqDTO
     * @return
     */
    Response<?> batchAddCommentContent(BatchAddCommentContentReqDTO batchAddCommentContentReqDTO);
}

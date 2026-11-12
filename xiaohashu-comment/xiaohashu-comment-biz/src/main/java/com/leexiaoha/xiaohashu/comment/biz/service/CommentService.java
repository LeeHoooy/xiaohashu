package com.leexiaoha.xiaohashu.comment.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.comment.biz.model.vo.PublishCommentReqVO;

/**
 * @author: leehoooy
 * @create: 2026/11/12 14:30
 * @description: 评论业务
 **/
public interface CommentService {

    /**
     * 发布评论
     * @param publishCommentReqVO
     * @return
     */
    Response<?> publishComment(PublishCommentReqVO publishCommentReqVO);
}

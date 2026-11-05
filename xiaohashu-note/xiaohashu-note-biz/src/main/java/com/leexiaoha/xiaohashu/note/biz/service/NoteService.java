package com.leexiaoha.xiaohashu.note.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.note.biz.model.vo.FindNoteDetailReqVO;
import com.leexiaoha.xiaohashu.note.biz.model.vo.FindNoteDetailRspVO;
import com.leexiaoha.xiaohashu.note.biz.model.vo.PublishNoteReqVO;
import com.leexiaoha.xiaohashu.note.biz.model.vo.UpdateNoteReqVO;

/**
 * @author: leehoooy
 * @create: 2026/11/5 09:48
 * @description: 笔记业务
 **/
public interface NoteService {
    /**
     * 笔记发布
     * @param publishNoteReqVO
     * @return
     */
    Response<?> publishNote(PublishNoteReqVO publishNoteReqVO);

    /**
     * 笔记详情
     * @param findNoteDetailReqVO
     * @return
     */
    Response<FindNoteDetailRspVO> findNoteDetail(FindNoteDetailReqVO findNoteDetailReqVO);

    /**
     * 笔记更新
     * @param updateNoteReqVO
     * @return
     */
    Response<?> updateNote(UpdateNoteReqVO updateNoteReqVO);
}

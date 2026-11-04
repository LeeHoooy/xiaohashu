package com.leexiaoha.xiaohashu.kv.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.kv.dto.req.AddNoteContentReqDTO;
import com.leexiaoha.xiaohashu.kv.dto.req.DeleteNoteContentReqDTO;
import com.leexiaoha.xiaohashu.kv.dto.req.FindNoteContentReqDTO;
import com.leexiaoha.xiaohashu.kv.dto.rsp.FindNoteContentRspDTO;

/**
 * @author: leehoooy
 * @create: 2026/11/4 14:59
 * @description: 笔记内容存储业务
 **/
public interface NoteContentService {
    /**
     * 添加笔记内容
     *
     * @param addNoteContentReqDTO
     * @return
     */
    Response<?> addNoteContent(AddNoteContentReqDTO addNoteContentReqDTO);

    /**
     * 查询笔记内容
     *
     * @param findNoteContentReqDTO
     * @return
     */
    Response<FindNoteContentRspDTO> findNoteContent(FindNoteContentReqDTO findNoteContentReqDTO);

    /**
     * 删除笔记内容
     *
     * @param deleteNoteContentReqDTO
     * @return
     */
    Response<?> deleteNoteContent(DeleteNoteContentReqDTO deleteNoteContentReqDTO);

}

package com.leexiaoha.xiaohashu.search.biz.service;

import com.leexiaoha.framework.common.response.PageResponse;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchNoteReqVO;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchNoteRspVO;
import com.leexiaoha.xiaohashu.search.dto.RebuildNoteDocumentReqDTO;


/**
 * @author: leehoooy
 * @create: 2026/11/11 17:04
 * @description: 笔记搜索业务
 **/
public interface NoteService {
    /**
     * 搜索笔记
     * @param searchNoteReqVO
     * @return
     */
    PageResponse<SearchNoteRspVO> searchNote(SearchNoteReqVO searchNoteReqVO);

    /**
     * 重建笔记文档
     * @param rebuildNoteDocumentReqDTO
     * @return
     */
    Response<Long> rebuildDocument(RebuildNoteDocumentReqDTO rebuildNoteDocumentReqDTO);
}

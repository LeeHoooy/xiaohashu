package com.leexiaoha.xiaohashu.count.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdRspDTO;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdsReqDTO;

import java.util.List;

/**
 * @author: leehoooy
 * @create: 2026/11/13 15:52
 * @description:
 **/
public interface NoteCountService {
    /**
     * 批量查询笔记计数
     * @param findNoteCountsByIdsReqDTO
     * @return
     */
    Response<List<FindNoteCountsByIdRspDTO>> findNotesCountData(FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO);
}

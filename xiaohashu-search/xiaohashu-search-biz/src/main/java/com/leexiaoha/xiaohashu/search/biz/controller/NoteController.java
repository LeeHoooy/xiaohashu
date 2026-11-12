package com.leexiaoha.xiaohashu.search.biz.controller;

import com.leexiaoha.framework.biz.operationlog.aspect.ApiOperationLog;
import com.leexiaoha.framework.common.response.PageResponse;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchNoteReqVO;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchNoteRspVO;
import com.leexiaoha.xiaohashu.search.biz.service.NoteService;
import com.leexiaoha.xiaohashu.search.dto.RebuildNoteDocumentReqDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: leehoooy
 * @create: 2026/11/11 16:48
 * @description: 笔记搜索服务
 **/
@RestController
@RequestMapping("/search")
@Slf4j
public class NoteController {

    @Resource
    private NoteService noteService;

    @PostMapping("/note")
    @ApiOperationLog(description = "搜索笔记")
    public PageResponse<SearchNoteRspVO> searchNote(@RequestBody @Validated SearchNoteReqVO searchNoteReqVO) {
        return noteService.searchNote(searchNoteReqVO);
    }

    // ===================================== 对其他服务提供的接口 =====================================
    @PostMapping("/note/document/rebuild")
    @ApiOperationLog(description = "用户文档重建")
    public Response<Long> rebuildDocument(@Validated @RequestBody RebuildNoteDocumentReqDTO rebuildNoteDocumentReqDTO) {
        return noteService.rebuildDocument(rebuildNoteDocumentReqDTO);
    }


}

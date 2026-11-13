package com.leexiaoha.xiaohashu.count.biz.controller;

import com.leexiaoha.framework.biz.operationlog.aspect.ApiOperationLog;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.count.biz.service.NoteCountService;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdRspDTO;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdsReqDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: leehoooy
 * @create: 2026/11/13 15:51
 * @description:
 **/
@RestController
@RequestMapping("/count")
@Slf4j
public class NoteCountController {

    @Resource
    private NoteCountService noteCountService;

    @PostMapping(value = "/notes/data")
    @ApiOperationLog(description = "批量获取笔记计数数据")
    public Response<List<FindNoteCountsByIdRspDTO>> findNotesCountData(@Validated @RequestBody FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO) {
        return noteCountService.findNotesCountData(findNoteCountsByIdsReqDTO);
    }

}

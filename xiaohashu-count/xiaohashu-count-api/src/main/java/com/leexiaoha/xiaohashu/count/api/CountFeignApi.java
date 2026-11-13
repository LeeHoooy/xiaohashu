package com.leexiaoha.xiaohashu.count.api;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.count.constant.ApiConstants;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdRspDTO;
import com.leexiaoha.xiaohashu.count.dto.FindNoteCountsByIdsReqDTO;
import com.leexiaoha.xiaohashu.count.dto.FindUserCountsByIdReqDTO;
import com.leexiaoha.xiaohashu.count.dto.FindUserCountsByIdRspDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author: leehoooy
 * @create: 2026/11/13 15:09
 * @description: 计数服务 Feign 接口
 **/
@FeignClient(name = ApiConstants.SERVICE_NAME)
public interface CountFeignApi {

    String PREFIX = "/count";

    /**
     * 查询用户计数
     *
     * @param findUserCountsByIdReqDTO
     * @return
     */
    @PostMapping(value = PREFIX + "/user/data")
    Response<FindUserCountsByIdRspDTO> findUserCount(@RequestBody FindUserCountsByIdReqDTO findUserCountsByIdReqDTO);

    /**
     * 批量查询笔记计数
     *
     * @param findNoteCountsByIdsReqDTO
     * @return
     */
    @PostMapping(value = PREFIX + "/notes/data")
    Response<List<FindNoteCountsByIdRspDTO>> findNotesCount(@RequestBody FindNoteCountsByIdsReqDTO findNoteCountsByIdsReqDTO);


}

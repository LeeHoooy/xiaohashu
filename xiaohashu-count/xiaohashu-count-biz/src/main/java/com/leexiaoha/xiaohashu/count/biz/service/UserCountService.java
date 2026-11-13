package com.leexiaoha.xiaohashu.count.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.count.dto.FindUserCountsByIdReqDTO;
import com.leexiaoha.xiaohashu.count.dto.FindUserCountsByIdRspDTO;

/**
 * @author: leehoooy
 * @create: 2026/11/13 14:57
 * @description: 用户计数业务
 **/
public interface UserCountService {
    /**
     * 查询用户相关计数
     * @param findUserCountsByIdReqDTO
     * @return
     */
    Response<FindUserCountsByIdRspDTO> findUserCountData(FindUserCountsByIdReqDTO findUserCountsByIdReqDTO);
}

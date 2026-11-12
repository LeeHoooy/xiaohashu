package com.leexiaoha.xiaohashu.search.biz.service;

import com.leexiaoha.framework.common.response.PageResponse;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchUserReqVO;
import com.leexiaoha.xiaohashu.search.biz.model.vo.SearchUserRspVO;
import com.leexiaoha.xiaohashu.search.dto.RebuildUserDocumentReqDTO;


/**
 * @author: leehoooy
 * @create: 2026/11/11 16:42
 * @description: 用户搜索业务
 **/
public interface UserService {
    /**
     * 搜索用户
     * @param searchUserReqVO
     * @return
     */
    PageResponse<SearchUserRspVO> searchUser(SearchUserReqVO searchUserReqVO);

    /**
     * 重建用户文档
     * @param rebuildUserDocumentReqDTO
     * @return
     */
    Response<Long> rebuildDocument(RebuildUserDocumentReqDTO rebuildUserDocumentReqDTO);
}


package com.leexiaoha.xiaohashu.note.biz.rpc;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.user.api.UserFeignApi;
import com.leexiaoha.xiaohashu.user.dto.req.FindUserByIdReqDTO;
import com.leexiaoha.xiaohashu.user.dto.resp.FindUserByIdRspDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author: leehoooy
 * @create: 2026/11/5 11:35
 * @description: 用户服务rpc服务
 **/
@Component
public class UserRpcService {
    @Resource
    private UserFeignApi userFeignApi;

    /**
     * 查询用户信息
     * @param userId
     * @return
     */
    public FindUserByIdRspDTO findById(Long userId) {
        FindUserByIdReqDTO findUserByIdReqDTO = new FindUserByIdReqDTO();
        findUserByIdReqDTO.setId(userId);

        Response<FindUserByIdRspDTO> response = userFeignApi.findById(findUserByIdReqDTO);

        if (Objects.isNull(response) || !response.isSuccess()) {
            return null;
        }

        return response.getData();
    }

}

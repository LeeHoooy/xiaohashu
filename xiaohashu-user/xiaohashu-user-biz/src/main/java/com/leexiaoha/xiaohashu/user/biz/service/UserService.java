package com.leexiaoha.xiaohashu.user.biz.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.user.biz.model.vo.UpdateUserInfoReqVO;
import com.leexiaoha.xiaohashu.user.dto.req.FindUserByIdReqDTO;
import com.leexiaoha.xiaohashu.user.dto.req.FindUserByPhoneReqDTO;
import com.leexiaoha.xiaohashu.user.dto.req.RegisterUserReqDTO;
import com.leexiaoha.xiaohashu.user.dto.req.UpdateUserPasswordReqDTO;
import com.leexiaoha.xiaohashu.user.dto.resp.FindUserByIdRspDTO;
import com.leexiaoha.xiaohashu.user.dto.resp.FindUserByPhoneRspDTO;

/**
 * @author: leehoooy
 * @create: 2026/11/3 21:50
 * @description: 用户业务
 **/
public interface UserService {
    /**
     * 更新用户信息
     *
     * @param updateUserInfoReqVO
     * @return
     */
    Response<?> updateUserInfo(UpdateUserInfoReqVO updateUserInfoReqVO);

    /**
     * 用户注册
     *
     * @param registerUserReqDTO
     * @return
     */
    Response<Long> register(RegisterUserReqDTO registerUserReqDTO);

    /**
     * 根据手机号查询用户信息
     *
     * @param findUserByPhoneReqDTO
     * @return
     */
    Response<FindUserByPhoneRspDTO> findByPhone(FindUserByPhoneReqDTO findUserByPhoneReqDTO);

    /**
     * 更新密码
     *
     * @param updateUserPasswordReqDTO
     * @return
     */
    Response<?> updatePassword(UpdateUserPasswordReqDTO updateUserPasswordReqDTO);

    /**
     * 根据用户 ID 查询用户信息
     *
     * @param findUserByIdReqDTO
     * @return
     */
    Response<FindUserByIdRspDTO> findById(FindUserByIdReqDTO findUserByIdReqDTO);
}

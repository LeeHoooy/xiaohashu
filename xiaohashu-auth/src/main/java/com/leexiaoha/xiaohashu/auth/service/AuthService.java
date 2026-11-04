package com.leexiaoha.xiaohashu.auth.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.auth.model.vo.user.UpdatePasswordReqVO;
import com.leexiaoha.xiaohashu.auth.model.vo.user.UserLoginReqVO;

/**
 * @author: leehoooy
 * @create: 2026/11/1 20:31
 * @description: 用户服务
 **/
public interface AuthService {
    /**
     * 登录和注册
     *
     * @param userLoginReqVO
     * @return
     */
    Response<String> loginAndRegister(UserLoginReqVO userLoginReqVO);

    /**
     * 退出登录
     *
     * @return
     */
    Response<?> logout();

    /**
     * 修改密码
     * @param updatePasswordReqVO
     * @return
     */
    Response<?> updatePassword(UpdatePasswordReqVO updatePasswordReqVO);
}

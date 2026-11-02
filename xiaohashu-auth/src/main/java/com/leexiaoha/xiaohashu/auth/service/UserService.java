package com.leexiaoha.xiaohashu.auth.service;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.auth.model.vo.user.UserLoginReqVO;

/**
 * @author: leehoooy
 * @create: 2026/11/1 20:31
 * @description: 用户服务
 **/
public interface UserService {
    /**
     * 登录和注册
     *
     * @param userLoginReqVO
     * @return
     */
    Response<String> loginAndRegister(UserLoginReqVO userLoginReqVO);
}

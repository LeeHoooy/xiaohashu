package com.leexiaoha.xiaohashu.auth.controller;

import com.leexiaoha.framework.biz.operationlog.aspect.ApiOperationLog;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.auth.domain.dataobject.UserDO;
import com.leexiaoha.xiaohashu.auth.model.vo.user.UpdatePasswordReqVO;
import com.leexiaoha.xiaohashu.auth.model.vo.user.UserLoginReqVO;
import com.leexiaoha.xiaohashu.auth.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author: leehoooy
 * @create: 2026/11/1 20:46
 * @description:
 **/
@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/login")
    @ApiOperationLog(description = "用户登录")
    public Response<String> loginAndRegister(@RequestBody @Validated UserLoginReqVO userLoginReqVO){
        return userService.loginAndRegister(userLoginReqVO);
    }

    @PostMapping("/logout")
    @ApiOperationLog(description = "账号登出")
    public Response<?> logout() {
        return userService.logout();
    }

    @PostMapping("/password/update")
    @ApiOperationLog(description = "修改密码")
    public Response<?> updatePassword(@Validated @RequestBody UpdatePasswordReqVO updatePasswordReqVO) {
        return userService.updatePassword(updatePasswordReqVO);
    }
}

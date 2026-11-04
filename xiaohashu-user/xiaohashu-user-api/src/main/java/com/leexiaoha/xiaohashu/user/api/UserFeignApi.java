package com.leexiaoha.xiaohashu.user.api;

import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.user.constant.ApiConstants;
import com.leexiaoha.xiaohashu.user.dto.req.FindUserByPhoneReqDTO;
import com.leexiaoha.xiaohashu.user.dto.req.RegisterUserReqDTO;
import com.leexiaoha.xiaohashu.user.dto.req.UpdateUserPasswordReqDTO;
import com.leexiaoha.xiaohashu.user.dto.resp.FindUserByPhoneRspDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author: leehoooy
 * @create: 2026/11/4 11:29
 * @description:
 **/
@FeignClient(name = ApiConstants.SERVICE_NAME)
public interface UserFeignApi {

    String PREFIX = "/user";

    /**
     * 用户注册
     *
     * @param registerUserReqDTO
     * @return
     */
    @PostMapping(value = PREFIX + "/register")
    Response<Long> registerUser(@RequestBody RegisterUserReqDTO registerUserReqDTO);

    @PostMapping(value = PREFIX + "/findByPhone")
    Response<FindUserByPhoneRspDTO> findByPhone(@RequestBody FindUserByPhoneReqDTO findUserByPhoneReqDTO);

    @PostMapping(value = PREFIX + "/password/update")
    Response<?> updatePassword(@RequestBody UpdateUserPasswordReqDTO updateUserPasswordReqDTO);

}

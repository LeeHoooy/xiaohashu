package com.leexiaoha.xiaohashu.user.relation.biz.service;

import com.leexiaoha.framework.common.response.PageResponse;
import com.leexiaoha.framework.common.response.Response;
import com.leexiaoha.xiaohashu.user.relation.biz.model.vo.*;

/**
 * @author: leehoooy
 * @create: 2026/11/6 11:53
 * @description: 关注业务
 **/
public interface RelationService {
    /**
     * 关注用户
     * @param followUserReqVO
     * @return
     */
    Response<?> follow(FollowUserReqVO followUserReqVO);

    /**
     * 取关用户
     * @param unfollowUserReqVO
     * @return
     */
    Response<?> unfollow(UnfollowUserReqVO unfollowUserReqVO);

    /**
     * 查询关注列表
     * @param findFollowingListReqVO
     * @return
     */
    PageResponse<FindFollowingUserRspVO> findFollowingList(FindFollowingListReqVO findFollowingListReqVO);

    /**
     * 查询粉丝列表
     * @param findFansListReqVO
     * @return
     */
    PageResponse<FindFansUserRspVO> findFansList(FindFansListReqVO findFansListReqVO);


}

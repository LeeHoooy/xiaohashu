package com.leexiaoha.xiaohashu.user.relation.biz.constant;

/**
 * @author: leehoooy
 * @create: 2026/11/5 16:28
 * @description:
 **/
public interface MQConstants {
    /**
     * Topic: 关注、取关共用一个
     */
    String TOPIC_FOLLOW_OR_UNFOLLOW = "FollowUnfollowTopic";

    /**
     * 关注标签
     */
    String TAG_FOLLOW = "Follow";

    /**
     * 取关标签
     */
    String TAG_UNFOLLOW = "Unfollow";

}

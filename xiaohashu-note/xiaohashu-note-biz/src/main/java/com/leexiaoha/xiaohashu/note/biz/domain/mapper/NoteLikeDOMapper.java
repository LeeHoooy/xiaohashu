package com.leexiaoha.xiaohashu.note.biz.domain.mapper;

import com.leexiaoha.xiaohashu.note.biz.domain.dataobject.NoteLikeDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NoteLikeDOMapper {
    int deleteByPrimaryKey(Long id);

    int insert(NoteLikeDO record);

    int insertSelective(NoteLikeDO record);

    NoteLikeDO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(NoteLikeDO record);

    int updateByPrimaryKey(NoteLikeDO record);

    int selectCountByUserIdAndNoteId(@Param("userId") Long userId, @Param("noteId") Long noteId);

    /**
     * 查询当前用户点赞的所有笔记信息
     * @param userId
     * @return
     */
    List<NoteLikeDO> selectByUserId(@Param("userId") Long userId);

    /**
     * 查询笔记是否被点赞
     * @param userId
     * @param noteId
     * @return
     */
    int selectNoteIsLiked(@Param("userId") Long userId, @Param("noteId") Long noteId);

    /**
     * 查询用户最新点赞的笔记id
     * @param userId
     * @param limit
     * @return
     */
    List<NoteLikeDO> selectLikedByUserIdAndLimit(@Param("userId") Long userId, @Param("limit")  int limit);

    /**
     * 新增笔记点赞记录，若已存在，则更新笔记点赞记录
     * @param noteLikeDO
     * @return
     */
    int insertOrUpdate(NoteLikeDO noteLikeDO);

    /**
     * 取消点赞
     * @param noteLikeDO
     * @return
     * 更新 status 字段为 0， 同时将 create_time 时间字段更新，
     * where 条件还加上了 status = 1 , 保证只有已点赞的笔记才能被执行更新操作，防止布隆过滤器误判情况下，也会被更新成功。
     */
    int update2UnlikeByUserIdAndNoteId(NoteLikeDO noteLikeDO);

    /**
     * 批量插入或更新
     * @param noteLikeDOS
     * @return
     */
    int batchInsertOrUpdate(@Param("noteLikeDOS") List<NoteLikeDO> noteLikeDOS);


}
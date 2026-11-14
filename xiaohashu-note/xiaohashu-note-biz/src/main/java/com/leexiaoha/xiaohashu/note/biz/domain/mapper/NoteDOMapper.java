package com.leexiaoha.xiaohashu.note.biz.domain.mapper;

import com.leexiaoha.xiaohashu.note.biz.domain.dataobject.NoteDO;
import com.leexiaoha.xiaohashu.note.biz.model.vo.NoteItemRspVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NoteDOMapper {
    /** 多查一条判断下一页，同时查询当前用户已落库的点赞状态。 */
    List<NoteItemRspVO> selectPublicNoteFeed(@Param("cursor") Long cursor, @Param("userId") Long userId);

    int deleteByPrimaryKey(Long id);

    int insert(NoteDO record);

    int insertSelective(NoteDO record);

    NoteDO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(NoteDO record);

    int updateByPrimaryKey(NoteDO record);

    int updateVisibleOnlyMe(NoteDO noteDO);

    int updateIsTop(NoteDO noteDO);

    int selectCountByNoteId(Long noteId);

    /**
     * 查询笔记的发布者用户 ID
     * @param noteId
     * @return
     */
    Long selectCreatorIdByNoteId(Long noteId);

    /**
     * 查询个人主页已发布笔记列表
     * @param creatorId
     * @param cursor
     * @return
     */
    List<NoteDO> selectPublishedNoteListByUserIdAndCursor(@Param("creatorId") Long creatorId,
                                                          @Param("cursor") Long cursor);


}

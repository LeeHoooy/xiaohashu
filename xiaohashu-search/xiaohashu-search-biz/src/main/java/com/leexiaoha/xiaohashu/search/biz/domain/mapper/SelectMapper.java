package com.leexiaoha.xiaohashu.search.biz.domain.mapper;

import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @author: leehoooy
 * @create: 2026/11/11 20:31
 * @description:
 **/
public interface SelectMapper {

    /**
     * 查询笔记文档所需的全字段数据
     * @param noteId 笔记发生变化	单篇笔记
     * @param userId 用户信息发生变化	该用户的所有笔记
     * @return
     */
    List<Map<String, Object>> selectEsNoteIndexData(@Param("noteId") Long noteId, @Param("userId") Long userId);

    /**
     * 查询用户索引所需的全字段数据
     * @param userId
     * @return
     */
    List<Map<String, Object>> selectEsUserIndexData(@Param("userId") Long userId);
}

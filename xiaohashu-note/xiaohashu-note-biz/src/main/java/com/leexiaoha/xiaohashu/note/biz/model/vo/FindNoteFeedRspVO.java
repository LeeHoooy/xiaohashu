package com.leexiaoha.xiaohashu.note.biz.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** 首页公开笔记流分页结果。 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FindNoteFeedRspVO {
    private List<NoteItemRspVO> notes;
    private Long nextCursor;
    private boolean hasMore;
}

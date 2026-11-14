package com.leexiaoha.xiaohashu.note.biz.model.vo;

import jakarta.validation.constraints.Positive;
import lombok.Data;

/** 首页公开笔记流；不传游标时查询第一页。 */
@Data
public class FindNoteFeedReqVO {
    @Positive(message = "游标必须大于 0")
    private Long cursor;
}

package com.leexiaoha.xiaohashu.kv.biz;

import com.leexiaoha.framework.common.utils.JsonUtils;
import com.leexiaoha.xiaohashu.kv.biz.domain.dataobject.NoteContentDO;
import com.leexiaoha.xiaohashu.kv.biz.repository.NoteContentRepository;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

/**
 * @author: leehoooy
 * @create: 2026/11/4 14:43
 * @description:
 **/
@SpringBootTest
@Slf4j
class CassandraTests {

    @Resource
    private NoteContentRepository noteContentRepository;

    /**
     * 测试插入数据
     */
    @Test
    @Disabled
    void testInsert() {
        NoteContentDO nodeContent = NoteContentDO.builder()
                .id(UUID.randomUUID())
                .content("代码测试笔记内容插入")
                .build();

        noteContentRepository.save(nodeContent);
    }

    @Test
    @Disabled
    void testUpdate() {
        NoteContentDO nodeContent = NoteContentDO.builder()
                .id(UUID.fromString("c6ef5f19-aa84-454d-bef3-d11720a25509"))
                .content("代码测试笔记内容更新")
                .build();

        noteContentRepository.save(nodeContent);
    }

    /**
     * 测试查询数据
     */
    @Test
    @Disabled
    void testSelect() {
        Optional<NoteContentDO> optional = noteContentRepository.findById(UUID.fromString("c6ef5f19-aa84-454d-bef3-d11720a25509"));
        optional.ifPresent(noteContentDO -> log.info("查询结果：{}", JsonUtils.toJsonString(noteContentDO)));
    }

    /**
     * 测试删除数据
     */
    @Test
    @Disabled
    void testDelete() {
        noteContentRepository.deleteById(UUID.fromString("c6ef5f19-aa84-454d-bef3-d11720a25509"));
    }



}

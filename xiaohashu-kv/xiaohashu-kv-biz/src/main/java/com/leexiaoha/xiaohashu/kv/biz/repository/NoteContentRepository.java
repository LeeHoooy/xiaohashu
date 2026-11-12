package com.leexiaoha.xiaohashu.kv.biz.repository;

import com.leexiaoha.xiaohashu.kv.biz.domain.dataobject.NoteContentDO;
import org.springframework.data.cassandra.repository.CassandraRepository;

import java.util.UUID;

/**
 * @author: leehoooy
 * @create: 2026/11/4 14:35
 * @description:
 **/
public interface NoteContentRepository extends CassandraRepository<NoteContentDO, UUID> {
}

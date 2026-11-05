package com.leexiaoha.xiaohashu.note.biz.rpc;

import com.leexiaoha.xiaohashu.distributed.id.generator.api.DistributedIdGeneratorFeignApi;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * @author: leehoooy
 * @create: 2026/11/5 09:35
 * @description: 分布式 ID 生成器 RPC 服务
 **/
@Component
public class DistributedIdGeneratorRpcService {
    @Resource
    private DistributedIdGeneratorFeignApi distributedIdGeneratorFeignApi;

    /**
     * 生成雪花算法 ID
     *
     * @return
     */
    public String getSnowflakeId() {
        // 对于笔记 ID，我们选择雪花算法 ID 来生成, 入参的 key 随便填即可。
        return distributedIdGeneratorFeignApi.getSnowflakeId("test");
    }

}

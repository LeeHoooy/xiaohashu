package com.leexiaoha.xiaohashu.search.biz.service;

import org.springframework.http.ResponseEntity;

/**
 * @author: leehoooy
 * @create: 2026/11/11 19:05
 * @description: 拓展词典
 **/
public interface ExtDictService {
    /**
     * 获取热更新词典
     * @return
     */
    ResponseEntity<String> getHotUpdateExtDict();
}

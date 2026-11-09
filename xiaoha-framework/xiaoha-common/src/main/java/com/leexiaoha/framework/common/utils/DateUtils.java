package com.leexiaoha.framework.common.utils;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 * @author: leehoooy
 * @create: 2026/11/6 14:01
 * @description: 日期工具类
 **/
public class DateUtils {

    /**
     * LocalDateTime 转时间戳
     *
     * @param localDateTime
     * @return
     */
    public static long localDateTime2Timestamp(LocalDateTime localDateTime) {
        return localDateTime.toInstant(ZoneOffset.UTC).toEpochMilli();
    }
}

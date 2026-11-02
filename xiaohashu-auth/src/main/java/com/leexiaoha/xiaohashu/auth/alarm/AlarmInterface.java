package com.leexiaoha.xiaohashu.auth.alarm;

/**
 * @author: leehoooy
 * @create: 2026/11/2 13:14
 * @description:
 **/
public interface AlarmInterface {
    /**
     * 发送告警信息
     *
     * @param message
     * @return
     */
    boolean send(String message);
}

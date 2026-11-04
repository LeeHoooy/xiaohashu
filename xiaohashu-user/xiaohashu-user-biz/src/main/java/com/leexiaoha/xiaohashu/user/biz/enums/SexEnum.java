package com.leexiaoha.xiaohashu.user.biz.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * @author: leehoooy
 * @create: 2026/11/3 21:49
 * @description: 性别
 **/
@Getter
@AllArgsConstructor
public enum SexEnum {

    WOMAN(0),
    MAN(1);

    private final Integer value;

    public static boolean isValid(Integer value) {
        for (SexEnum sexEnum : SexEnum.values()) {
            if (Objects.equals(value, sexEnum.getValue())) {
                return true;
            }
        }
        return false;
    }

}

package com.surge.server.common.utils;

import lombok.experimental.UtilityClass;

/**
 * 字符串标准化工具。
 */
@UtilityClass
public class StringUtils {

    /**
     * 将空字符串转换为 null，不处理仅包含空白字符的字符串。
     */
    public String emptyToNull(String value) {
        return value != null && value.isEmpty() ? null : value;
    }
}

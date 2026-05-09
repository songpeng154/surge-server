package com.surge.server.infra.orm.utils;

import com.surge.server.infra.orm.translator.JimmerExceptionTranslator;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class ExceptionTranslatorUtils {
    /**
     * 通用派发方法
     */
    public static Exception dispatch(
            List<JimmerExceptionTranslator> translators,
            Function<JimmerExceptionTranslator, Exception> action
    ) {
        
        return translators.stream()
                // 执行异常处理
                .map(action)
                // 过滤掉 null 值
                .filter(Objects::nonNull)
                // 找到第一个不为 null 的异常
                .findFirst()
                // 如果全都是 null，就返回 null
                .orElse(null);
    }
}

package com.surge.server.infra.translation.annotation;

import com.surge.server.infra.translation.enums.TranslationType;

import java.lang.annotation.*;

/**
 * 标记需要自动翻译的字段。
 * <p>
 * 目标字段必须是 {@code String} 类型，框架会根据源字段的值自动查询翻译结果并填充。
 * <p>
 * </pre>
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Translator {

    /**
     * 翻译类型
     */
    TranslationType type();

    /**
     * 源字段名。为空时自动推断（去掉目标字段名的 Name 后缀）。
     */
    String mapper() default "";

    /**
     * 字典编码，仅 {@link TranslationType#DICT} 类型使用。
     */
    String dictCode() default "";
}

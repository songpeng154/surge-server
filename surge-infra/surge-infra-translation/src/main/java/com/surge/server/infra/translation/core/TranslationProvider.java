package com.surge.server.infra.translation.core;

import com.surge.server.infra.translation.enums.TranslationType;

/**
 * 翻译提供者接口。
 * <p>
 * 每个实现类负责一种 {@link TranslationType} 的翻译逻辑，
 * 从 {@link TranslationContext} 读取待查 Key，批量查库后将结果写回 context。
 */
public interface TranslationProvider {

    /**
     * 当前 Provider 负责的翻译类型。
     */
    TranslationType type();

    /**
     * 执行批量翻译。
     * <p>
     * 从 context 读取输入，查库后通过 {@code context.putResult()} 写回结果。
     *
     * @param context 翻译上下文
     */
    void translate(TranslationContext context);
}

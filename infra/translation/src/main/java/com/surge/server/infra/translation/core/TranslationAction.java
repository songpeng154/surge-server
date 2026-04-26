package com.surge.server.infra.translation.core;

/**
 * 翻译回填动作。
 * <p>
 * 扫描阶段通过闭包捕获目标对象和字段，回填阶段从上下文读取结果并写入。
 */
@FunctionalInterface
public interface TranslationAction {

    /**
     * 从 context 读取翻译结果并写入目标字段。
     */
    void fill(TranslationContext context);
}
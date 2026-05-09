package com.surge.server.infra.translation.core;

import com.surge.server.infra.translation.enums.TranslationType;

import java.util.*;

/**
 * 翻译上下文，承载输入（待查 Key）和输出（翻译结果）。
 * <p>
 * 所有数据按 {@code (type, param, sourceValue)} 三元组索引。
 * 其中 param 用于分组：ID 类型为空串，DICT 类型为 dictCode。
 */
public class TranslationContext {

    /** 输入存储：type → param → sourceValue 集合 */
    private final Map<TranslationType, Map<String, Set<Object>>> inputStore = new EnumMap<>(TranslationType.class);

    /** 输出存储：type → param → sourceValue → 翻译文本 */
    private final Map<TranslationType, Map<String, Map<Object, String>>> outputStore = new EnumMap<>(TranslationType.class);

    /**
     * 登记一个待翻译的 Key。
     *
     * @param type        翻译类型
     * @param sourceValue 源值
     * @param param       分组参数（DICT 为 dictCode，其他为空串）
     */
    public void addKey(TranslationType type, Object sourceValue, String param) {
        inputStore.computeIfAbsent(type, k -> new HashMap<>())
                .computeIfAbsent(param, k -> new HashSet<>())
                .add(sourceValue);
    }

    /**
     * 获取按 param 分组的输入数据。
     *
     * @return param → sourceValue 集合，无数据时返回 null
     */
    public Map<String, Set<Object>> getGroupedInput(TranslationType type) {
        return inputStore.get(type);
    }

    /**
     * 获取所有待翻译的值，忽略分组。
     */
    public Set<Object> getAllValues(TranslationType type) {
        Map<String, Set<Object>> grouped = inputStore.get(type);
        if (grouped == null) return Set.of();
        Set<Object> all = new HashSet<>();
        grouped.values().forEach(all::addAll);
        return all;
    }

    /**
     * 检查指定类型是否有待处理的输入。
     */
    public boolean hasInput(TranslationType type) {
        return inputStore.containsKey(type);
    }

    /**
     * 写入一条翻译结果。
     *
     * @param type        翻译类型
     * @param sourceValue 源值
     * @param param       分组参数（与 addKey 时一致）
     * @param text        翻译后的文本
     */
    public void putResult(TranslationType type, Object sourceValue, String param, String text) {
        outputStore.computeIfAbsent(type, k -> new HashMap<>())
                .computeIfAbsent(param, k -> new HashMap<>())
                .put(sourceValue, text);
    }

    /**
     * 读取翻译结果。
     *
     * @return 翻译后的文本，未找到返回 null
     */
    public String getResult(TranslationType type, Object sourceValue, String param) {
        Map<String, Map<Object, String>> typeMap = outputStore.get(type);
        if (typeMap == null) return null;
        Map<Object, String> paramMap = typeMap.get(param);
        return paramMap != null ? paramMap.get(sourceValue) : null;
    }
}
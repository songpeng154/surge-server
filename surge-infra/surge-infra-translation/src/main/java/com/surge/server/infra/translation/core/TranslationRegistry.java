package com.surge.server.infra.translation.core;

import com.surge.server.infra.translation.enums.TranslationType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 翻译提供者注册中心，管理所有 {@link TranslationProvider} 实例。
 */
@Component
public class TranslationRegistry {

    private final Map<TranslationType, TranslationProvider> providerMap;

    public TranslationRegistry(List<TranslationProvider> providers) {
        this.providerMap = providers.stream()
                .collect(Collectors.toMap(TranslationProvider::type, p -> p));
    }

    /**
     * 执行指定类型的翻译。无输入或无对应 Provider 时直接跳过。
     */
    public void executeTranslate(TranslationType type, TranslationContext context) {
        if (!context.hasInput(type)) return;
        TranslationProvider provider = providerMap.get(type);
        if (provider == null) return;
        provider.translate(context);
    }
}

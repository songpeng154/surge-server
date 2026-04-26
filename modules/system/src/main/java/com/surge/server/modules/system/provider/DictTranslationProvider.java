package com.surge.server.modules.system.provider;

import com.surge.server.infra.translation.core.TranslationContext;
import com.surge.server.infra.translation.core.TranslationProvider;
import com.surge.server.infra.translation.enums.TranslationType;
import com.surge.server.modules.system.service.dict.DictItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 字典翻译：dictValue → dictLabel。
 */
@Component
@RequiredArgsConstructor
public class DictTranslationProvider implements TranslationProvider {
    
    private final DictItemService dictItemService;
    
    @Override
    public TranslationType type() {
        return TranslationType.DICT;
    }
    
    @Override
    public void translate(TranslationContext context) {
        Map<String, Set<Object>> grouped = context.getGroupedInput(type());
        if (grouped == null || grouped.isEmpty()) return;
        
        // 构建 dictCode -> values 的精确映射（将 Integer 等 sourceValue 转为 String）
        Map<String, Collection<String>> dictCodeValuesMap = grouped.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().stream().map(String::valueOf).collect(Collectors.toSet())
                ));
        
        // 精确查库：(code=A and value in(x,y)) OR (code=B and value in(z))
        Map<String, Map<String, String>> labelMap =
                dictItemService.getLabelMapByCodes(dictCodeValuesMap);
        
        // 遍历原始分组，用原始 sourceValue（Object）写回 context 保证类型匹配
        grouped.forEach((dictCode, sourceValues) -> {
            Map<String, String> valueToLabel = labelMap.get(dictCode);
            if (valueToLabel == null) return;
            for (Object sourceValue : sourceValues) {
                String label = valueToLabel.get(String.valueOf(sourceValue));
                if (label != null) {
                    context.putResult(type(), sourceValue, dictCode, label);
                }
            }
        });
    }
}

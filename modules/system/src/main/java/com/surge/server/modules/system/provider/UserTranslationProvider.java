package com.surge.server.modules.system.provider;

import com.surge.server.infra.translation.core.TranslationContext;
import com.surge.server.infra.translation.core.TranslationProvider;
import com.surge.server.infra.translation.enums.TranslationType;
import com.surge.server.modules.system.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 用户 ID → 用户昵称 翻译。
 */
@Component
@RequiredArgsConstructor
public class UserTranslationProvider implements TranslationProvider {
    private final UserService userService;
    
    @Override
    public TranslationType type() {
        return TranslationType.USER_ID_TO_NAME;
    }
    
    @Override
    public void translate(TranslationContext context) {
        Set<Object> ids = context.getAllValues(type());
        if (ids.isEmpty()) return;
        
        List<Long> userIds = ids.stream().map(id -> ((Number) id).longValue()).toList();
        Map<Long, String> nameMap = userService.getNicknameMapByIds(userIds);
        
        nameMap.forEach((id, name) -> context.putResult(type(), id, "", name));
    }
}

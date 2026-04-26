package com.surge.server.infra.orm.interceptor;

import com.surge.server.infra.orm.entity.BaseEntity;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
import org.babyfish.jimmer.sql.DraftInterceptor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AuditDraftInterceptor implements DraftInterceptor<BaseEntity, BaseEntityDraft> {
    
    @Override
    public void beforeSave(@NonNull BaseEntityDraft draft, BaseEntity original) {
        if (original == null) {
            draft.setCreateBy(1L);
            draft.setCreateTime(LocalDateTime.now());
        } else {
            draft.setUpdateBy(1L);
            draft.setUpdateTime(LocalDateTime.now());
        }
    }
}

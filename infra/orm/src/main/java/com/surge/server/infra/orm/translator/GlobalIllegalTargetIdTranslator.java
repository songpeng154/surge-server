package com.surge.server.infra.orm.translator;

import com.surge.server.infra.orm.utils.ExceptionTranslatorUtils;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GlobalIllegalTargetIdTranslator implements ExceptionTranslator<SaveException.IllegalTargetId> {
    private final List<JimmerExceptionTranslator> translators;
    
    @Nullable
    @Override
    public Exception translate(SaveException.@NonNull IllegalTargetId ex, @Nullable Args args) {
        return ExceptionTranslatorUtils.dispatch(translators, translator -> translator.translateIllegalTargetId(ex, args));
    }
}

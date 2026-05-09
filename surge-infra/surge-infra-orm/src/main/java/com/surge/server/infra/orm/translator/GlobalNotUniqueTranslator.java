package com.surge.server.infra.orm.translator;

import com.surge.server.infra.orm.utils.ExceptionTranslatorUtils;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GlobalNotUniqueTranslator implements ExceptionTranslator<SaveException.NotUnique> {
    
    // 直接注入所有的“保存异常翻译器”
    private final List<JimmerExceptionTranslator> translators;
    
    @Override
    public Exception translate(SaveException.@NonNull NotUnique ex, Args args) {
        return ExceptionTranslatorUtils.dispatch(translators, translator -> translator.translateNotUnique(ex, args));
    }
}

package com.surge.server.modules.system.translator;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.translator.JimmerExceptionTranslator;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.model.entity.DictProps;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.springframework.stereotype.Component;

@Component
public class DictExceptionTranslator implements JimmerExceptionTranslator {
    @Override
    public Exception translateNotUnique(SaveException.NotUnique e, ExceptionTranslator.Args args) {
        if (e.isMatched(DictProps.NAME)) return new BusinessException(SystemCode.DICT_NAME_EXISTS);
        if (e.isMatched(DictProps.CODE)) return new BusinessException(SystemCode.DICT_CODE_EXISTS);
        
        return null;
    }
}

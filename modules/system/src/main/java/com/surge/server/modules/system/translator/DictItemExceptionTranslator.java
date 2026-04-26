package com.surge.server.modules.system.translator;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.translator.JimmerExceptionTranslator;
import com.surge.server.modules.system.entity.DictItemProps;
import com.surge.server.modules.system.enums.SystemModuleCodeEnum;
import lombok.extern.slf4j.Slf4j;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DictItemExceptionTranslator implements JimmerExceptionTranslator {
    @Override
    public Exception translateNotUnique(SaveException.NotUnique e, ExceptionTranslator.Args args) {
        if (e.isMatched(DictItemProps.LABEL, DictItemProps.DICT)) {
            return new BusinessException(SystemModuleCodeEnum.DICT_ITEM_LABEL_EXISTS);
        }
        if (e.isMatched(DictItemProps.VALUE, DictItemProps.DICT))
            return new BusinessException(SystemModuleCodeEnum.DICT_ITEM_VALUE_EXISTS);
        
        return null;
    }
    
    @Override
    public Exception translateIllegalTargetId(SaveException.IllegalTargetId e, ExceptionTranslator.Args args) {
        if (e.getProp() == DictItemProps.DICT.unwrap())
            return new BusinessException(SystemModuleCodeEnum.DICT_ITEM_ILLEGAL_PARENT_DICT_ID, e.getTargetIds());
        return null;
    }
}

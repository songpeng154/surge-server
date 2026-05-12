package com.surge.server.modules.system.translator;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.translator.JimmerExceptionTranslator;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.model.entity.RoleProps;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.springframework.stereotype.Component;

@Component
public class RoleExceptionTranslator implements JimmerExceptionTranslator {
    @Override
    public Exception translateNotUnique(SaveException.NotUnique e, ExceptionTranslator.Args args) {
        //  验证角色名是否存在
        if (e.isMatched(RoleProps.NAME)) return new BusinessException(SystemCode.ROLE_NAME_EXISTS);
        
        //  验证角色标识是否存在
        if (e.isMatched(RoleProps.CODE)) return new BusinessException(SystemCode.ROLE_CODE_EXISTS);
        
        return null;
    }
    
    @Override
    public Exception translateIllegalTargetId(SaveException.IllegalTargetId e, ExceptionTranslator.Args args) {
        if (e.getProp() == RoleProps.USERS.unwrap()) {
            return new BusinessException(SystemCode.ROLE_ILLEGAL_USER_ID, e.getTargetIds());
        }
        if (e.getProp() == RoleProps.PERMISSIONS.unwrap()) {
            return new BusinessException(SystemCode.ROLE_ILLEGAL_ORG_ID, e.getTargetIds());
        }
        return null;
    }
}

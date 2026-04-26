package com.surge.server.modules.system.translator;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.translator.JimmerExceptionTranslator;
import com.surge.server.modules.system.entity.UserProps;
import com.surge.server.modules.system.enums.SystemModuleCodeEnum;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;
import org.springframework.stereotype.Component;

@Component
public class UserExceptionTranslator implements JimmerExceptionTranslator {
    @Override
    public Exception translateNotUnique(SaveException.NotUnique e, ExceptionTranslator.Args args) {
        //  验证账号是否存在
        if (e.isMatched(UserProps.ACCOUNT)) return new BusinessException(SystemModuleCodeEnum.USER_ACCOUNT_EXISTS);
        
        //  验证手机号是否存在
        if (e.isMatched(UserProps.PHONE_NUMBER))
            return new BusinessException(SystemModuleCodeEnum.USER_PHONE_NUMBER_EXISTS);
        
        //  验证邮箱是否存在
        if (e.isMatched(UserProps.EMAIL)) return new BusinessException(SystemModuleCodeEnum.USER_EMAIL_EXISTS);
        return null;
    }
    
    @Override
    public Exception translateIllegalTargetId(SaveException.IllegalTargetId e, ExceptionTranslator.Args args) {
        if (e.getProp() == UserProps.ROLES.unwrap()) {
            return new BusinessException(SystemModuleCodeEnum.USER_ILLEGAL_ROLE_ID, e.getTargetIds());
        }
        if (e.getProp() == UserProps.ORGANIZATION.unwrap()) {
            return new BusinessException(SystemModuleCodeEnum.USER_ILLEGAL_ORG_ID, e.getTargetIds());
        }
        return null;
    }
}

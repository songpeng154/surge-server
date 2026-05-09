package com.surge.server.infra.orm.translator;

import org.babyfish.jimmer.sql.exception.SaveException;
import org.babyfish.jimmer.sql.runtime.ExceptionTranslator;

public interface JimmerExceptionTranslator {
    /**
     * 处理唯一约束冲突 (默认放行)
     *
     * @param e    SaveException.NotUnique
     * @param args ExceptionTranslator.Args
     * @return Exception
     */
    default Exception translateNotUnique(SaveException.NotUnique e, ExceptionTranslator.Args args) {
        return null;
    }
    
    /**
     * 处理关联了不存在的非法 ID (默认放行)
     *
     * @param e    SaveException.IllegalTargetId
     * @param args ExceptionTranslator.Args
     * @return Exception
     */
    default Exception translateIllegalTargetId(SaveException.IllegalTargetId e, ExceptionTranslator.Args args) {
        return null;
    }
}

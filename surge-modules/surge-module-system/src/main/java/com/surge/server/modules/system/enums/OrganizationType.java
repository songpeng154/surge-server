package com.surge.server.modules.system.enums;

import org.babyfish.jimmer.sql.EnumType;

@EnumType(EnumType.Strategy.NAME)
public enum OrganizationType {
    /**
     * 公司
     */
    COMPANY,
    
    /**
     * 部门
     */
    DEPARTMENT,

    /**
     * 团队
     */
    TEAM,
}

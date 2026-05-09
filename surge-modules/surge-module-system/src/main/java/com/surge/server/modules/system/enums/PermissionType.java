package com.surge.server.modules.system.enums;

import org.babyfish.jimmer.sql.EnumType;

@EnumType(EnumType.Strategy.NAME)
public enum PermissionType {
    /**
     * 目录
     */
    DIRECTORY,
    /**
     * 菜单
     */
    MENU,
    /**
     * 按钮
     */
    BUTTON;
}

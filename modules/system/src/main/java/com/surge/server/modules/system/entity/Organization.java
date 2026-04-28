package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntity;
import com.surge.server.modules.system.enums.OrganizationType;
import org.babyfish.jimmer.sql.*;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name = "sys_organization")
public interface Organization extends BaseEntity {
    /**
     * 组织 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 父组织 ID
     */
    @IdView
    @Nullable
    Long parentId();
    
    /**
     * 组织名称
     */
    String name();
    
    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    CommonStatus status();
    
    /**
     * 组织类型
     */
    OrganizationType type();
    
    /**
     * 逻辑删除
     */
    @LogicalDeleted("true")
    boolean deleted();
    
    /**
     * 父组织
     */
    @ManyToOne
    @Nullable
    Organization parent();
}

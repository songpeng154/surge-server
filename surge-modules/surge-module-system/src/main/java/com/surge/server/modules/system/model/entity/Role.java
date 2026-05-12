package com.surge.server.modules.system.model.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntity;
import jakarta.annotation.Nullable;
import org.babyfish.jimmer.sql.*;

import java.util.List;

@Entity
@Table(name = "sys_role")
public interface Role extends BaseEntity {
    /**
     * 角色 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 角色名称
     */
    @Key(group = "name")
    String name();
    
    /**
     * 角色标识
     */
    @Key(group = "code")
    String code();
    
    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    CommonStatus status();
    
    /**
     * 描述
     */
    @Nullable
    String description();
    
    /**
     * 逻辑删除
     */
    @LogicalDeleted("true")
    boolean deleted();
    
    
    /**
     * 用户列表
     */
    @ManyToMany(mappedBy = "roles")
    List<User> users();
    
    /**
     * 权限列表
     */
    @ManyToMany
    @JoinTable(
            name = "sys_role_permission",
            joinColumnName = "role_id",
            inverseJoinColumnName = "permission_id",
            logicalDeletedFilter = @JoinTable.LogicalDeletedFilter(
                    columnName = "deleted",
                    value = "true"
            )
    )
    List<Permission> permissions();
}

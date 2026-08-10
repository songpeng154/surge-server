package com.surge.server.modules.system.model.entity;

import com.surge.server.common.enums.Gender;
import com.surge.server.infra.orm.entity.BaseEntity;
import com.surge.server.modules.system.enums.UserStatus;
import jakarta.annotation.Nullable;
import org.babyfish.jimmer.sql.*;

import java.util.List;

@Entity
@Table(name = "sys_user")
public interface User extends BaseEntity {
    /**
     * 用户 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 组织 ID
     */
    @IdView
    long organizationId();
    
    /**
     * 账号
     */
    @Key(group = "account")
    String account();
    
    /**
     * 邮箱
     * <p>
     * 空字符串表示未填写，保存前会归一化为 null；非空邮箱需要保证唯一。
     */
    @Nullable
    @Key(group = "email")
    String email();
    
    /**
     * 手机号
     * <p>
     * 空字符串表示未填写，保存前会归一化为 null；非空手机号需要保证唯一。
     */
    @Nullable
    @Key(group = "phoneNumber")
    String phoneNumber();
    
    /**
     * 密码
     */
    String password();
    
    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    UserStatus status();
    
    /**
     * 昵称
     */
    String nickname();
    
    /**
     * 头像
     */
    @Nullable
    String avatar();
    
    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    @Nullable
    Gender gender();
    
    /**
     * 逻辑删除
     */
    @LogicalDeleted
    long deleted();
    
    /**
     * 组织
     */
    @ManyToOne
    Organization organization();
    
    /**
     * 角色列表
     */
    @ManyToMany()
    @JoinTable(
            name = "sys_user_role",
            joinColumnName = "user_id",
            inverseJoinColumnName = "role_id",
            logicalDeletedFilter = @JoinTable.LogicalDeletedFilter(
                    columnName = "deleted",
                    type = long.class
            )
    )
    List<Role> roles();
}

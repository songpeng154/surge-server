package com.surge.server.modules.system.model.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntity;
import jakarta.annotation.Nullable;
import org.babyfish.jimmer.sql.*;

import java.util.List;

/**
 * 字典类型表
 * 对应数据库表: sys_dict
 */
@Entity
@Table(name = "sys_dict")
public interface Dict extends BaseEntity {
    /**
     * 字典 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 字典名称
     */
    @Key(group = "name")
    String name();
    
    /**
     * 字典编码 (核心业务键)
     */
    @Key(group = "code")
    String code();
    
    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    CommonStatus status();
    
    /**
     * 描述
     */
    @Nullable
    String description();
    
    /**
     * 字典项列表
     */
    @OneToMany(mappedBy = "dict")
    List<DictItem> dictItems();
}
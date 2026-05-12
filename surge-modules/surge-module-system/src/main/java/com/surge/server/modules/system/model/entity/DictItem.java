package com.surge.server.modules.system.model.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntity;
import org.babyfish.jimmer.sql.*;
import org.jetbrains.annotations.Nullable;

@Entity
@Table(name = "sys_dict_item")
public interface DictItem extends BaseEntity {
    /**
     * 字典项 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 字典 ID
     */
    @IdView
    long dictId();
    
    /**
     * 字典项标签
     */
    @Key()
    String label();
    
    /**
     * 字典项编码
     */
    @Key(group = "value_dictId")
    String value();
    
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
     * 排序号
     */
    @Nullable
    Integer sortNum();
    
    /**
     * 主题颜色
     */
    @Nullable
    String themeColor();
    
    /**
     * 主题类型
     */
    @Nullable
    String themeType();
    
    /**
     * 字典
     */
    @ManyToOne
    @Key()
    @Key(group = "value_dictId")
    @OnDissociate(DissociateAction.CHECK)
    Dict dict();
}


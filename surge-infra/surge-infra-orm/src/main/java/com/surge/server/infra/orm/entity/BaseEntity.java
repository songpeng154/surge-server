package com.surge.server.infra.orm.entity;

import jakarta.annotation.Nullable;
import org.babyfish.jimmer.sql.MappedSuperclass;

import java.time.LocalDateTime;

@MappedSuperclass
public interface BaseEntity {
    /**
     * 创建者
     */
    @Nullable
    Long createBy();
    
    /**
     * 创建时间
     */
    @Nullable
    LocalDateTime createTime();
    
    /**
     * 更新者
     */
    @Nullable
    Long updateBy();
    
    /**
     * 更新时间
     */
    @Nullable
    LocalDateTime updateTime();
}

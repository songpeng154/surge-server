package com.surge.server.infra.orm.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.babyfish.jimmer.Page;

import java.util.List;

@Data
@AllArgsConstructor
public class PageResult<T> {
    /**
     * 数据总数
     */
    private long total;
    
    /**
     * 分页总数
     */
    private long pageTotal;
    
    /**
     * 数据列表
     */
    private List<T> records;
    
    
    public static <T> PageResult<T> of(Page<T> jPage) {
        return new PageResult<>(
                jPage.getTotalRowCount(),
                jPage.getTotalPageCount(),
                jPage.getRows()
        );
    }
}

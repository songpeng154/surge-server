package com.surge.server.infra.orm.entity;

import lombok.Data;
import org.babyfish.jimmer.spring.repository.SpringOrders;
import org.babyfish.jimmer.sql.ast.table.Props;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;

import java.util.List;
import java.util.stream.Collectors;

@Data
public class SortParam {
    /**
     * 排序字段
     */
    private String field;
    
    /**
     * 排序方式
     */
    private Sort.Direction order;
    
    /**
     * 转换为Spring data Sort对象
     *
     * @param sortParams 排序参数列表
     * @return Spring data Sort对象
     */
    public static Sort toSpringSort(List<SortParam> sortParams) {
        List<Order> orders = sortParams.stream()
                .filter(sort -> sort.getField() != null)
                .map(sort -> new Order(sort.getOrder(), sort.getField()))
                .collect(Collectors.toList());
        return Sort.by(orders);
    }
    
    public static org.babyfish.jimmer.sql.ast.query.Order[] toOrders(Props table, List<SortParam> sortParams) {
        return SpringOrders.toOrders(table, toSpringSort(sortParams));
    }
}

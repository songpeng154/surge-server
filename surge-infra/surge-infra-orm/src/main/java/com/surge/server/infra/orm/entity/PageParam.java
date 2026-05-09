package com.surge.server.infra.orm.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PageParam {
    /**
     * 当前页数,从 1 开始
     */
    @NotNull(message = "分页页数不能为空")
    @Min(value = 1, message = "分页页数最小值为 1")
    private Integer pageNo;
    
    /**
     * 每页条数，默认值为 10
     */
    @NotNull(message = "每页条数不能为空")
    @Min(value = 1, message = "每页条数最小值为 1")
    @Max(value = 1000, message = "每页条数最大值为 1000")
    private Integer pageSize;
    
    /**
     * 获取原始页数
     *
     * @return 原始页数
     */
    @JsonIgnore
    public int getRawPageNo() {
        return this.pageNo - 1;
    }
}

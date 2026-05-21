package com.rms.common;

import lombok.Data;

/**
 * 分页查询参数封装
 *
 * @author RMS
 */
@Data
public class PageQuery {
    
    /**
     * 当前页码(从1开始)
     */
    private Integer pageNum = 1;
    
    /**
     * 每页条数
     */
    private Integer pageSize = 10;
    
    /**
     * 排序字段
     */
    private String orderBy;
    
    /**
     * 排序方式: asc/desc
     */
    private String orderDirection = "desc";

    /**
     * 获取偏移量(MySQL OFFSET)
     */
    public Integer getOffset() {
        return (pageNum - 1) * pageSize;
    }
}

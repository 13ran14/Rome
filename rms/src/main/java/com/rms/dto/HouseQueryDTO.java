package com.rms.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 房源查询DTO
 *
 * @author RMS
 */
@Data
public class HouseQueryDTO {
    
    /**
     * 关键词(标题/地址/小区)
     */
    private String keyword;
    
    /**
     * 城市
     */
    private String city;
    
    /**
     * 行政区
     */
    private String district;
    
    /**
     * 最低价格
     */
    private BigDecimal minPrice;
    
    /**
     * 最高价格
     */
    private BigDecimal maxPrice;
    
    /**
     * 最小面积
     */
    private BigDecimal minArea;
    
    /**
     * 最大面积
     */
    private BigDecimal maxArea;
    
    /**
     * 户型
     */
    private String layout;
    
    /**
     * 状态: 1-上架, 0-下架, -1-已租
     */
    private Integer status;
    
    /**
     * 标签ID列表
     */
    private java.util.List<Long> tagIds;
    
    /**
     * 当前页码
     */
    private Integer pageNum = 1;
    
    /**
     * 每页条数
     */
    private Integer pageSize = 10;
}

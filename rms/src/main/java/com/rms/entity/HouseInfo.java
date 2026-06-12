package com.rms.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 房源信息实体类
 *
 * @author RMS
 */
@Data
@TableName("house_info")
public class HouseInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属中介ID(数据隔离)
     */
    private Long agentId;

    /**
     * 房源标题
     */
    @Excel(name = "标题")
    private String title;

    /**
     * 租金(元/月)
     */
    @Excel(name = "租金(元/月)")
    private BigDecimal price;

    /**
     * 建筑面积(平米)
     */
    @Excel(name = "面积(㎡)")
    private BigDecimal area;

    /**
     * 详细地址
     */
    @Excel(name = "详细地址")
    private String address;

    /**
     * 小区名称
     */
    @Excel(name = "小区")
    private String community;

    /**
     * 行政区
     */
    @Excel(name = "行政区")
    private String district;

    /**
     * 城市
     */
    @Excel(name = "城市")
    private String city;

    /**
     * 户型(如: 2室1厅1卫)
     */
    @Excel(name = "户型")
    private String layout;

    /**
     * 所在楼层
     */
    @Excel(name = "楼层")
    private Integer floor;

    /**
     * 总楼层
     */
    @Excel(name = "总楼层")
    private Integer totalFloor;

    /**
     * 朝向(南北通透/东/南/西/北)
     */
    @Excel(name = "朝向")
    private String orientation;

    /**
     * 装修情况(毛坯/简装/精装/豪装)
     */
    @Excel(name = "装修")
    private String decoration;

    /**
     * 是否有电梯: 0-无, 1-有
     */
    @Excel(name = "电梯", replace = {"无_0", "有_1"})
    private Integer elevator;

    /**
     * 状态: 1-上架, 0-下架, -1-已租
     */
    @Excel(name = "状态", replace = {"已租_-1", "下架_0", "上架_1"})
    private Integer status;

    /**
     * 房源描述/备注
     */
    @Excel(name = "描述")
    private String description;

    /**
     * 分享唯一码
     */
    private String shareCode;

    /**
     * 浏览次数
     */
    @Excel(name = "浏览次数")
    private Integer viewCount;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    @Excel(name = "创建时间", format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Excel(name = "更新时间", format = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 房源图片列表（非数据库字段）
     */
    @TableField(exist = false)
    private List<HouseMedia> mediaList;
}

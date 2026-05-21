package com.rms.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 房源媒体(图片/视频)实体类
 *
 * @author RMS
 */
@Data
@TableName("house_media")
public class HouseMedia implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 房源ID
     */
    private Long houseId;

    /**
     * 媒体URL(图片/视频)
     */
    private String url;

    /**
     * 类型: 1-图片, 2-视频
     */
    private Integer type;

    /**
     * 排序值(越小越靠前)
     */
    private Integer sort;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}

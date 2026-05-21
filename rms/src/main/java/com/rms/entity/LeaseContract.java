package com.rms.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 租赁合同实体类
 *
 * @author RMS
 */
@Data
@TableName("lease_contract")
public class LeaseContract implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 合同编号
     */
    private String contractNo;

    /**
     * 房源ID
     */
    private Long houseId;

    /**
     * 中介ID
     */
    private Long agentId;

    /**
     * 承租人姓名
     */
    private String tenantName;

    /**
     * 承租人电话
     */
    private String tenantPhone;

    /**
     * 承租人身份证号
     */
    private String tenantIdCard;

    /**
     * 承租人邮箱
     */
    private String tenantEmail;

    /**
     * 紧急联系人
     */
    private String emergencyContact;

    /**
     * 紧急联系电话
     */
    private String emergencyPhone;

    /**
     * 起租日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 月租金(元)
     */
    private BigDecimal rentAmount;

    /**
     * 支付方式: 押一付三/押一付一/半年付/年付
     */
    private String paymentMethod;

    /**
     * 押金(元)
     */
    private BigDecimal deposit;

    /**
     * 中介费(元)
     */
    private BigDecimal agencyFee;

    /**
     * 合同备注
     */
    private String remark;

    /**
     * 状态: 1-进行中, 2-已到期, 3-已退租, 4-已违约
     */
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

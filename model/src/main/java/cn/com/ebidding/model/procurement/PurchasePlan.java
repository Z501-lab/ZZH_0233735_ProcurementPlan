package cn.com.ebidding.model.procurement;

import cn.com.ebidding.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 采购计划主表实体
 * 对应表：ZZH_PURCHASE_PLAN
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ZZH_PURCHASE_PLAN")
public class PurchasePlan extends BaseEntity {
    @TableId(type = IdType.ASSIGN_ID)
    private String planId;

    private String planName;
    private String year;
    private String attachmentIds;
    private String status;

    // 审批相关
    private LocalDateTime submitTime;
    private String approveUserId;
    private LocalDateTime approveTime;
    private String approveRemark;

    // 汇总字段
    private BigDecimal totalAmount;
}
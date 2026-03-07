package cn.com.ebidding.model.procurement;

import cn.com.ebidding.model.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 采购计划明细实体
 * 对应表：ZZH_PURCHASE_PLAN_DETAIL
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ZZH_PURCHASE_PLAN_DETAIL")
public class PurchasePlanDetail extends BaseEntity {
    @TableId(type = IdType.ASSIGN_ID)
    private String detailId;

    private String planId;
    private Integer sortNo;
    private String purchaseName;
    private String purchaseCategory;
    private String purchaseMethod;
    private BigDecimal estimatedPrice;
    private LocalDate planPurchaseTime;
    private String fundSource;
    private String remark;
}
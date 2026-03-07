package cn.com.ebidding.model.procurement.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PlanVO {
    private String planId;
    private String planName;
    private String year;
    private String status;
    private String attachmentIds;
    private BigDecimal totalAmount;

    // 关联展示
    private String createUserName;
    private LocalDateTime createTime;
    private LocalDateTime submitTime;

    private String approveUserName;
    private LocalDateTime approveTime;
    private String approveRemark;

    private List<PlanDetailVO> details;

    @Data
    public static class PlanDetailVO {
        private String detailId;
        private Integer sortNo;
        private String purchaseName;
        private String purchaseCategory;
        private String purchaseMethod;
        private BigDecimal estimatedPrice;
        private LocalDate planPurchaseTime;
        private String fundSource;
        private String remark;
    }
}
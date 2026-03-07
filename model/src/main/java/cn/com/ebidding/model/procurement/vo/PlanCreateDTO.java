package cn.com.ebidding.model.procurement.vo;
import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Data
public class PlanCreateDTO {
    @NotBlank(message = "计划名称不能为空") private String planName;
    @NotBlank(message = "年度不能为空") private String year;
    private List<String> attachmentIds;

    @Valid
    @Size(min = 1, message = "至少需要一条采购明细")
    private List<PlanDetailDTO> details;

    @Data
    public static class PlanDetailDTO {
        @NotBlank(message = "采购名称不能为空") private String purchaseName;
        private String purchaseCategory;
        private String purchaseMethod;
        private java.math.BigDecimal estimatedPrice;
        private java.time.LocalDate planPurchaseTime;
        private String fundSource;
        private String remark;
    }
}
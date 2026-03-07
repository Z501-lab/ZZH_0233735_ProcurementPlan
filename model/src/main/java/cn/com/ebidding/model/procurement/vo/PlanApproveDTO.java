package cn.com.ebidding.model.procurement.vo;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class PlanApproveDTO {
    @NotBlank(message = "计划 ID 不能为空")
    private String planId;

    @NotNull(message = "审批结果不能为空")
    private Boolean passed; // true=通过，false=退回

    @NotBlank(message = "审批意见不能为空")
    private String remark;
}
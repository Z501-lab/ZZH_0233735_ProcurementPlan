package cn.com.ebidding.model.common.constant;
import lombok.AllArgsConstructor;
import lombok.Getter;
@Getter @AllArgsConstructor
public enum PlanStatusEnum {
    SAVED("已保存"), APPROVING("审批中"), REJECTED("审批退回"), EFFECTIVE("已生效");
    private final String code;
}
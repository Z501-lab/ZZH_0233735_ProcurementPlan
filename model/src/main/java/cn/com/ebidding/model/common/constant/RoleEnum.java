package cn.com.ebidding.model.common.constant;
import lombok.AllArgsConstructor;
import lombok.Getter;
@Getter @AllArgsConstructor
public enum RoleEnum {
    EMPLOYEE("EMPLOYEE", "普通员工"),
    LEADER("LEADER", "部门领导"),
    ADMIN("ADMIN", "系统管理员");
    private final String code, desc;
}
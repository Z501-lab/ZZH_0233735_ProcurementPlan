package cn.com.ebidding.model.common.tool;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RCode {
    // --- 通用 ---
    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录失效"),
    FORBIDDEN(403, "无权限执行此操作"),
    NOT_FOUND(404, "数据不存在"),
    INTERNAL_SERVER_ERROR(500, "系统内部异常"),

    // --- 用户模块 (文档: 登录、角色) ---
    USER_LOGIN_FAIL(1001, "用户名或密码错误"),
    USER_DISABLED(1002, "账号已被禁用"),
    ROLE_INVALID(1003, "无效的角色类型"),

    // --- 采购计划模块 (文档: 状态流转) ---
    PLAN_NOT_FOUND(2001, "采购计划不存在"),
    PLAN_STATUS_INVALID(2002, "当前状态不允许执行此操作"),
    PLAN_ONLY_DRAFT_EDITABLE(2003, "只有“已保存”状态的计划可编辑"),
    PLAN_SUBMIT_FAIL(2004, "提交审批失败"),
    PLAN_AMOUNT_ERROR(2005, "计划金额异常"),

    // --- 审批模块 (文档: 领导审批、回避原则) ---
    APPROVE_PERMISSION_DENIED(3001, "只有部门领导可进行审批"),
    APPROVE_SELF_FORBIDDEN(3002, "不能审批自己提交的计划"),
    APPROVE_STATUS_WRONG(3003, "该计划不在“审批中”状态，无法审批"),
    APPROVE_REMARK_EMPTY(3004, "审批意见不能为空");

    private final int code;
    private final String message;
}
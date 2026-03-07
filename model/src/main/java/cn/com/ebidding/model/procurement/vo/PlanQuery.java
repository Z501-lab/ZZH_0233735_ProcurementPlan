package cn.com.ebidding.model.procurement.vo;

import lombok.Data;

@Data
public class PlanQuery {
    private String planName;      // 模糊查询
    private String status;        // 精确匹配 (已保存/审批中...)
    private String year;          // 年度
    private String createUserName;// 创建人姓名模糊查询

    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
package cn.com.ebidding.model.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 系统用户实体
 * 对应表：ZZH_SYS_USER
 */
@Data
@TableName("ZZH_SYS_USER")
public class SysUser {
    @TableId(type = IdType.ASSIGN_ID)
    private String userId;

    private String username;
    private String password;
    private String realName;
    private String role; // EMPLOYEE, LEADER, ADMIN
    private String deptId;
    private String email;
    private Integer isActive;

    // 该表无 update_date 和 is_deleted，手动定义
    private LocalDateTime createTime;
}
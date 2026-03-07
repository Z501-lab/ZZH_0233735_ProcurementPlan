package cn.com.ebidding.model.system.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysUserVO {
    private String userId;
    private String username;
    private String realName;
    private String role;
    private String deptId;
    private String email;
    private Integer isActive;
    private LocalDateTime createTime;
}
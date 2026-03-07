package cn.com.ebidding.model.common.exception;

import cn.com.ebidding.model.common.tool.RCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final int code;
    public BusinessException(String message) { super(message); this.code = RCode.FAIL.getCode(); }
    public BusinessException(RCode rCode) { super(rCode.getMessage()); this.code = rCode.getCode(); }
    public BusinessException(RCode rCode, String message) { super(message); this.code = rCode.getCode(); }
}
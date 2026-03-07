package cn.com.ebidding.model.common.tool;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.lang.Nullable;
import org.springframework.util.ObjectUtils;
import java.io.Serializable;
import java.util.Optional;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class R<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private int code;
    private boolean success;
    private T data;
    private String msg;

    private R(RCode rcode) { this(rcode, null, rcode.getMessage()); }
    private R(RCode rcode, String msg) { this(rcode, null, msg); }
    private R(RCode rcode, T data) { this(rcode, data, rcode.getMessage()); }
    private R(RCode rcode, T data, String msg) { this(rcode.getCode(), data, msg); }
    public R(int code, T data, String msg) {
        this.code = code; this.data = data; this.msg = msg;
        this.success = RCode.SUCCESS.getCode() == code;
    }

    public static boolean isSuccess(@Nullable R<?> result) {
        return Optional.ofNullable(result)
                .map(x -> ObjectUtils.nullSafeEquals(RCode.SUCCESS.getCode(), x.code))
                .orElse(Boolean.FALSE);
    }

    public static <T> R<T> success() { return new R<>(RCode.SUCCESS); }
    public static <T> R<T> success(T data) { return new R<>(RCode.SUCCESS, data); }
    public static <T> R<T> success(T data, String msg) { return new R<>(RCode.SUCCESS, data, msg); }
    public static <T> R<T> fail(String msg) { return new R<>(RCode.FAIL, msg); }
    public static <T> R<T> fail(RCode rCode) { return new R<>(rCode); }
    public static <T> R<T> fail(RCode rCode, String msg) { return new R<>(rCode, msg); }
    public static <T> R<T> fail(int code, String msg) { return new R<>(code, null, msg); }
}
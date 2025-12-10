package com.runleez.api.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Status {
    /**
     * 返回状态码
     * 0表示成功返回，其他异常返回
     */
    private int code;

    /**
     * 描述信息
     */
    private String msg;
    
    public static Status newStatus(int code, String msg) {
        return new Status(code, msg);
    }
    
    public static Status newStatus(StatusEnum statusEnum, Object... msgs) {
        String msg;
        if (msgs.length > 0) {
            msg = String.format(statusEnum.getMsg(), msgs);
        } else {
            msg = statusEnum.getMsg();
        }
        return newStatus(statusEnum.getCode(), msg);
    }
}

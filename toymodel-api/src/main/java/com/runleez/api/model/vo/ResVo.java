package com.runleez.api.model.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class ResVo<T> implements Serializable {
    /**
     * 返回结果说明
     */
    private Status status;

    /**
     * 返回数据实体
     */
    private T result;
    
    public ResVo(){
        
    }
    
    public ResVo(Status status) {
        this.status = status;
    }
    
    public ResVo(T t) {
        this.status = Status.newStatus(StatusEnum.SUCCESS);
        this.result = t;
    }
    
    public static <T> ResVo<T> ok(T t) {
        return new ResVo<T>(t);
    }
    
    public static <T> ResVo<T> fail(StatusEnum statusEnum, Object... msgs) {
        return new ResVo<T>(Status.newStatus(statusEnum, msgs));
    }
    
    
}

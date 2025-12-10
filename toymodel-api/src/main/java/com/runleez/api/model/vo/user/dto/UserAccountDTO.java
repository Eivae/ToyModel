package com.runleez.api.model.vo.user.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserAccountDTO implements Serializable {
    /**
     * 用户名
     */
    private String userName;

    /**
     * 用户登录密码
     */
    private String password;
}

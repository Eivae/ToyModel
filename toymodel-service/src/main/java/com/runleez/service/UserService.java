package com.runleez.service;

import com.runleez.api.model.vo.user.dto.UserAccountDTO;
import com.runleez.repository.entity.UserAccountDO;

public interface UserService {

    /**
     * 保存用户账号和密码
     */

    /**
     * 查询用户账号信息
     */
    UserAccountDO queryUserAccountById(long id);
    UserAccountDO queryUserAccountByName(String username);
    
    boolean saveUserInfo(UserAccountDO userAccountDO);
}

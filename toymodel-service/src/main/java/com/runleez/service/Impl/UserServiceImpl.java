package com.runleez.service.Impl;

import com.runleez.api.model.vo.user.dto.UserAccountDTO;
import com.runleez.repository.dao.UserDAO;
import com.runleez.repository.entity.UserAccountDO;
import com.runleez.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements UserService {
    
    @Resource
    private UserDAO userDAO;

    @Override
    public UserAccountDO queryUserAccountById(long id) {
        return userDAO.queryUserAccount(id);
    }
    
    @Override
    public UserAccountDO queryUserAccountByName(String username) {
        return userDAO.queryUserAccountByName(username);
    }

    @Override
    public boolean saveUserInfo(UserAccountDO userAccountDO) {
        return userDAO.insertUser(userAccountDO);
    }
}

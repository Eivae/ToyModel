package com.runleez.repository.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.runleez.api.model.vo.user.dto.UserAccountDTO;
import com.runleez.converter.UserAccountConverter;
import com.runleez.repository.entity.UserAccountDO;
import com.runleez.repository.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

@Repository
public class UserDAO extends ServiceImpl<UserMapper, UserAccountDO> {

    @Resource
    private UserMapper userMapper;

    /**
     * 查询用户基本信息
     */
    public UserAccountDO queryUserAccount(long id) {
        return userMapper.selectById(id);
//        UserAccountDO userAccountDO = userMapper.selectById(id);
//        return UserAccountConverter.toDTO(userAccountDO);
    }
    
    public UserAccountDO queryUserAccountByName(String username){
        return userMapper.queryUserAccountByName(username);
    }
    
    public boolean insertUser(UserAccountDO userAccountDO) {
        return userMapper.insert(userAccountDO) == 1;
    }
}

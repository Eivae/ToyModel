package com.runleez.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runleez.repository.entity.UserAccountDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<UserAccountDO> {
    @Select("select * from toymodel.user where user_name = #{username}")
    UserAccountDO queryUserAccountByName(String username);
}

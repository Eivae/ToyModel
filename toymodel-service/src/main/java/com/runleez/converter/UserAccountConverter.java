package com.runleez.converter;

import com.runleez.api.model.vo.user.dto.UserAccountDTO;
import com.runleez.repository.entity.UserAccountDO;

public class UserAccountConverter {
    public static UserAccountDO toDO(UserAccountDTO userAccountDTO) {
        UserAccountDO userAccountDO = new UserAccountDO();
        userAccountDO.setUserName(userAccountDTO.getUserName());
        userAccountDO.setPassword(userAccountDTO.getPassword());
        return userAccountDO;
    }
    
    public static UserAccountDTO toDTO(UserAccountDO userAccountDO) {
        UserAccountDTO userAccountDTO = new UserAccountDTO();
        userAccountDTO.setUserName(userAccountDO.getUserName());
        userAccountDTO.setPassword(userAccountDO.getPassword());
        return userAccountDTO;
    }
}

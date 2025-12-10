package com.runleez.controller;

import com.runleez.repository.entity.UserAccountDO;
import com.runleez.service.Impl.UserServiceImpl;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@CrossOrigin(origins = "*")
public class UserRestController {
    
    @Resource
    private UserServiceImpl userService;
    
    
    @RequestMapping("user/{id}")
    public String queryUserInfo(@PathVariable long id) {
        UserAccountDO userAccountDO = userService.queryUserAccountById(id);
        return "User name: " + userAccountDO.getUserName() + "    password: " + userAccountDO.getPassword();
    }
    
//    @RequestMapping("login")
//    public void saveUser(@RequestParam String userName, @RequestParam String password) {
//        UserAccountDO userAccountDO = new UserAccountDO();
//        userAccountDO.setUserName(userName);
//        userAccountDO.setPassword(password);
//        userService.saveUserInfo(userAccountDO);
//    }
    
//    @RequestMapping("login")
//    public void saveUser(@RequestBody UserAccountDO userAccountDO) {
//        System.out.println("username: " + userAccountDO.getUserName() + "    password: " + userAccountDO.getPassword());
//    }
    
    @RequestMapping("login")
    public boolean loginCheck(@RequestBody UserAccountDO loginUserInfo) {
        UserAccountDO userAccountDO =  userService.queryUserAccountByName(loginUserInfo.getUserName());
        return userAccountDO != null && loginUserInfo.getPassword().equals(userAccountDO.getPassword());
    }

    @RequestMapping("register")
    public boolean registerUser(@RequestBody UserAccountDO userAccountDO) {
        System.out.println("username: " + userAccountDO.getUserName() + "    password: " + userAccountDO.getPassword());
        return userService.saveUserInfo(userAccountDO);
    }
}

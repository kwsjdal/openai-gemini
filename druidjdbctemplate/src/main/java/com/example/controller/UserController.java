package com.example.controller;

import com.example.pojo.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/getAllUsers")
    public String  getAllUsers() {
        return userService.getAllUsers().toString();
    }
    //根据id获取用户
    @GetMapping("/getUserById/{id}")
    public String getUserById(@PathVariable int id) {
        return userService.getUserById(id).toString();
    }
    //添加用户
    @GetMapping("/addUser")
    public String addUser() {
        User user = new User();
        user.setName("张三");
        user.setSex("男");
      return  userService.addUser(user) > 0 ?"添加成功":"添加失败";
    }
    //修改用户
    @GetMapping("/updateUser")
    public String updateUser() {
        User user = new User();
        user.setId(1);
        user.setName("ljh");
        user.setSex("男");
        return  userService.updateUser(user) > 0 ?"修改成功":"修改失败";
    }
//删除用户
    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable int id) {
        return  userService.deleteUser(id) > 0 ?"删除成功":"删除失败";
    }

}

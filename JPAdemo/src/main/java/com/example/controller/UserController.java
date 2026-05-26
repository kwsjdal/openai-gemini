package com.example.controller;

import com.example.pojo.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    //查询所有用户
    @GetMapping("/getAllUser")
    public String getAllUser(){
        return userService.findAll().toString();
    }

    //根据id查询用户
    @GetMapping("/getUserById/{id}")
    public String getUserById(@PathVariable Integer id){
        return userService.findById(id).toString();
    }

    //添加用户
    @GetMapping("/addUser")
    public String addUser(){
        User user = new User();
        user.setName("张三JPA");
        user.setSex("男");
        return userService.addUser(user) != null ? "添加成功" : "添加失败";
    }

    //修改用户 ✅ 改回GetMapping，兼容浏览器直接访问
    @GetMapping("/updateUser")
    public String updateUser(){
        User user = new User();
        user.setId(3);
        user.setName("ljhJPA");
        user.setSex("男");
        return userService.updateUser(user) != null ? "修改成功" : "修改失败";
    }

    //删除用户
    @GetMapping("/deleteUserById/{id}")
    public String deleteUserById(@PathVariable Integer id){
        if (userService.findById(id) != null){
        userService.deleteUser(id);
        return "删除成功";
        }
        return "删除失败";
    }

    //分页查询
    @GetMapping("/getUserByPage/{current}/{size}")
    public String getUserByPage(@PathVariable Integer current, @PathVariable Integer size) {
        PageRequest pageable = PageRequest.of(current-1, size);
        Page<User> page = userService.findAll(pageable);
        String result = "总页数：" + page.getTotalPages() + "\n" + "总记录数：" + page.getTotalElements() + "\n" + "当前页数据：" + page.getContent() + ". 当前页" + page.getNumber();
        return result;
    }
}

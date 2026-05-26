package com.example.service;

import com.example.pojo.User;

import java.util.List;

public interface UserService {
    //获取所有用户
    public List<User> getAllUsers();
    //根据id查询用户
    public User getUserById(int id);
    //添加用户
    public int addUser(User user);
    //修改用户
    public int updateUser(User user);
    //根据id删除用户
    public int deleteUser(int id);

}

package com.example.service;

import com.example.dao.UserDao;
import com.example.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserDao userDao;

    //查询所有用户
    public List<User> findAll() {
        return userDao.findAll();
    }

    //根据id查询用户
    public User findById(Integer id) {
        return userDao.findById(id).orElse(null);
    }

    //添加用户
    public User addUser(User user) {
        return userDao.save(user);
    }

    //修改用户
    public User updateUser(User user) {
        return userDao.save(user);
    }

    //删除用户
    public void deleteUser(Integer id) {
        userDao.deleteById(id);
    }

    //分页查询
    public Page<User> findAll(Pageable pageable) {
        return userDao.findAll(pageable);
    }
}

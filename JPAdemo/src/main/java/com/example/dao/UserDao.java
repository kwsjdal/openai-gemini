package com.example.dao;

import com.example.pojo.User;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserDao extends JpaRepository<User, Integer> {
    //查询所有用户
    public List<User> findAll();

    //根据id查询用户
    public Optional<User> findById(Integer id);

    //添加或修改用户
    public User save(User user);

    //删除用户
    public void deleteById(Integer id);

    //分页查询
    public Page<User> findAll(Pageable pageable);
}

package com.example.dao;

import com.example.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao{
@Autowired
private JdbcTemplate jdbcTemplate;
    @Override
    public List<User> getAll() {
        String sql = "select * from user";
        List<User> users = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
        return users;
    }

    @Override
    public User getUserById(int id) {
        String sql = "select * from user where id = ?";
        User user = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), id);
        return user;
    }

    @Override
    public int addUser(User user) {
        String sql = "insert into user(name,sex) values(?,?)";
        return jdbcTemplate.update(sql, user.getName(), user.getSex());

    }

    @Override
    public int updateUser(User user) {
        String sql = "update user set name = ?,sex = ? where id = ?";
        return jdbcTemplate.update(sql, user.getName(), user.getSex(), user.getId());
    }

    @Override
    public int deleteUser(int id) {
        String sql = "delete from user where id = ?";
        return jdbcTemplate.update(sql, id);
    }
}

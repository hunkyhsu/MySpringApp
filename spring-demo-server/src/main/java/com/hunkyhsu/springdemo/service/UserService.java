package com.hunkyhsu.springdemo.service;

import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public List<User> getAllUsers() {
        return userMapper.getUsers();
    }

    public User getUserById(Long id) {
        return userMapper.getUserById(id);
    }

    public User getUserByUsername(String username) {
        return userMapper.getUserByUsername(username);
    }

    public void createUser(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        userMapper.insert(user);
    }

    public void updateUser(Long id, UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        user.setId(id);
        userMapper.update(user);
    }

    public void deleteUser(Long id) {
        userMapper.delete(id);
    }

//    public List<User> getHighPayingUsers(Double minAmount) {
//        return userMapper.findHighPaidOrders(minAmount);
//    }
}


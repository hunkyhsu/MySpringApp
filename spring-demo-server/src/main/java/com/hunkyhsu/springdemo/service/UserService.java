package com.hunkyhsu.springdemo.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.dto.UserPageQueryDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * Gets all users.
     *
     * @return the all users
     */
    public List<User> getAllUsers() {
        return userMapper.getUsers();
    }

    /**
     * Gets user by id.
     *
     * @param id the id
     * @return the user by id
     */
    public User getUserById(Long id) {
        return userMapper.getUserById(id);
    }

    public User getUserByUsername(String username) {
        return userMapper.getUserByUsername(username);
    }

    /**
     * Create user.
     *
     * @param userDTO the user dto
     */
    public void createUser(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        userMapper.insert(user);
    }

    /**
     * Update user.
     *
     * @param id      the id
     * @param userDTO the user dto
     */
    public void updateUser(Long id, UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        user.setId(id);
        userMapper.update(user);
    }

    /**
     * Delete user.
     *
     * @param id the id
     */
    public void deleteUser(Long id) {
        userMapper.delete(id);
    }

    /**
     * Page query the table users.
     *
     * @param userPageQueryDTO the user page query dto
     * @return the page info
     */
    public PageInfo<User> pageQuery(UserPageQueryDTO userPageQueryDTO) {
        PageHelper.startPage(userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        List<User> users = userMapper.getUsers();
        return new PageInfo<>(users);
    }

//    public List<User> getHighPayingUsers(Double minAmount) {
//        return userMapper.findHighPaidOrders(minAmount);
//    }
}


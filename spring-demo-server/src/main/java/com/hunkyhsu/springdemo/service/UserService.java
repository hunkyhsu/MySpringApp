package com.hunkyhsu.springdemo.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hunkyhsu.springdemo.constant.MessageConstant;
import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.dto.UserLoginDTO;
import com.hunkyhsu.springdemo.dto.UserPageQueryDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.exception.BaseException;
import com.hunkyhsu.springdemo.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class UserService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public User login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();

        User user = userMapper.getUserByUsername(username);

        if (user == null) {
            log.warn("Login failed: user not found - username: {}", username);
            throw new BaseException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            log.warn("Login failed: password error - username: {}", username);
            throw new BaseException(MessageConstant.PASSWORD_ERROR);
        }
        log.info("Login successful - username: {}, userId: {}", username, user.getId());
        return user;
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
        // encode the password
        String encodePassword = passwordEncoder.encode(userDTO.getPassword());
        user.setPassword(encodePassword);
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


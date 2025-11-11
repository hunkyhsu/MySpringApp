package com.hunkyhsu.springdemo.mapper;

import com.hunkyhsu.springdemo.annotation.AutoFill;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.enumeration.OperationType;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * Describing the SQL operations With Table users.
 */
@Mapper
public interface UserMapper {
    /**
     * Gets all users.
     *
     * @return the users
     */
    @Select("SELECT * FROM users ORDER BY id")
    List<User> getUsers();

    /**
     * Gets user by id.
     *
     * @param id the id
     * @return the user by id
     */
    @Select("SELECT * FROM users WHERE id = #{id}")
    User getUserById(Long id);

    /**
     * Gets user by username.
     *
     * @param username the username
     * @return the user by username
     */
    @Select("SELECT * FROM users WHERE username = #{username}")
    User getUserByUsername(String username);

    /**
     * Insert Into Table users.
     *
     * @param user the user
     */
    @Insert("INSERT INTO users(username, password, email, phone, gender, create_time, update_time) " +
            "VALUES" +
            " (#{username}, #{password}, #{email}, #{phone}, #{gender}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @AutoFill(value = OperationType.INSERT)
    void insert(User user);

    /**
     * Update Into Table users.
     *
     * @param user the user
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(User user);

    /**
     * Delete From Table users.
     *
     * @param id the id
     */
    @Delete("DELETE FROM users WHERE id=#{id}")
    void delete(Long id);

    //List<UserDTO> findHighPaidOrders(Double minAmount);
}

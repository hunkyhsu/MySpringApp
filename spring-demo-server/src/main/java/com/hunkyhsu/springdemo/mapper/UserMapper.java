package com.hunkyhsu.springdemo.mapper;

import com.hunkyhsu.springdemo.annotation.AutoFill;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.enumeration.OperationType;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM users")
    List<User> getUsers();

    @Select("SELECT * FROM users WHERE id = #{id}")
    User getUserById(Long id);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User getUserByUsername(String username);
    
    @Insert("INSERT INTO users(username, password, email, phone, gender, create_time, update_time) " +
            "VALUES" +
            " (#{username}, #{password}, #{email}, #{phone}, #{gender}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @AutoFill(value = OperationType.INSERT)
    void insert(User user);

    @AutoFill(value = OperationType.UPDATE)
    void update(User user);

    @Delete("DELETE FROM users WHERE id=#{id}")
    void delete(Long id);

    //List<UserDTO> findHighPaidOrders(Double minAmount);
}

package com.hunkyhsu.springdemo.mapper;

import com.hunkyhsu.springdemo.annotation.AutoFill;
import com.hunkyhsu.springdemo.entity.Order;
import com.hunkyhsu.springdemo.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    @Select("SELECT * FROM orders")
    List<Order> findAll();

    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order findById(Long id);

    @Insert("INSERT INTO orders(user_id, pay_status, amount, remark) " +
            "VALUES " +
            "(#{userId}, #{payStatus}, #{amount}, #{remark})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @AutoFill(value = OperationType.INSERT)
    void insert(Order order);

    @AutoFill(value = OperationType.UPDATE)
    void update(Order order);

    @Delete("DELETE FROM orders WHERE id=#{id}")
    void delete(Long id);
}

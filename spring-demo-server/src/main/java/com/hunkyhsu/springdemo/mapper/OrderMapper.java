package com.hunkyhsu.springdemo.mapper;

import com.hunkyhsu.springdemo.annotation.AutoFill;
import com.hunkyhsu.springdemo.entity.Order;
import com.hunkyhsu.springdemo.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * Describing the SQL operations With Table orders.
 */
@Mapper
public interface OrderMapper {
    /**
     * Get All Orders
     *
     * @return List of Orders
     */
    @Select("SELECT * FROM orders")
    List<Order> getAllOrders();

    /**
     * Find order by id In Table orders.
     *
     * @param id the id
     * @return the order
     */
    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order findOrderById(Long id);

    /**
     * Insert Into Table orders.
     *
     * @param order the order
     */
    @Insert("INSERT INTO orders(user_id, pay_status, amount, remark, create_time, update_time) " +
            "VALUES " +
            "(#{userId}, #{payStatus}, #{amount}, #{remark}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @AutoFill(value = OperationType.INSERT)
    void insert(Order order);

    /**
     * Update Into Table orders.
     *
     * @param order the order
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Order order);

    /**
     * Delete From Table orders.
     *
     * @param id the id
     */
    @Delete("DELETE FROM orders WHERE id=#{id}")
    void delete(Long id);
}

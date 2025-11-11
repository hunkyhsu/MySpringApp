package com.hunkyhsu.springdemo.service;

import com.hunkyhsu.springdemo.dto.OrderDTO;
import com.hunkyhsu.springdemo.entity.Order;
import com.hunkyhsu.springdemo.mapper.OrderMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderMapper orderMapper;

    public OrderService(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    /**
     * Gets all orders.
     *
     * @return the all orders
     */
    public List<Order> getAllOrders() {
        return orderMapper.getAllOrders();
    }

    /**
     * Gets order by id.
     *
     * @param id the id
     * @return the order by id
     */
    public Order getOrderById(Long id) {
        return orderMapper.findOrderById(id);
    }

    /**
     * Create order.
     *
     * @param orderDTO the order dto
     */
    public void createOrder(OrderDTO orderDTO) {
        Order order = new Order();
        BeanUtils.copyProperties(orderDTO, order);
        orderMapper.insert(order);
    }

    /**
     * Update order.
     *
     * @param id       the id
     * @param orderDTO the order dto
     */
    public void updateOrder(Long id, OrderDTO orderDTO) {
        Order order = new Order();
        BeanUtils.copyProperties(orderDTO, order);
        order.setId(id);
        orderMapper.update(order);
    }

    /**
     * Delete order.
     *
     * @param id the id
     */
    public void deleteOrder(Long id) {
        orderMapper.delete(id);
    }
}


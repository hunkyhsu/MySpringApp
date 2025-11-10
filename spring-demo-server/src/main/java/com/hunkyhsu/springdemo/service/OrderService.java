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

    public List<Order> getAllOrders() {
        return orderMapper.findAll();
    }

    public Order getOrderById(Long id) {
        return orderMapper.findById(id);
    }

    public void createOrder(OrderDTO orderDTO) {
        Order order = new Order();
        BeanUtils.copyProperties(orderDTO, order);
        orderMapper.insert(order);
    }

    public void updateOrder(Long id, OrderDTO orderDTO) {
        Order order = new Order();
        BeanUtils.copyProperties(orderDTO, order);
        order.setId(id);
        orderMapper.update(order);
    }

    public void deleteOrder(Long id) {
        orderMapper.delete(id);
    }
}


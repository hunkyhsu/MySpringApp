package com.hunkyhsu.springdemo.controller;

import com.hunkyhsu.springdemo.dto.OrderDTO;
import com.hunkyhsu.springdemo.entity.Order;
import com.hunkyhsu.springdemo.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
@CrossOrigin
@Slf4j
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public void createOrders(@RequestBody OrderDTO orderDTO) {
        log.info("Creating order {}", orderDTO);
        orderService.createOrder(orderDTO);
    }

    @GetMapping
    public List<Order> getAllUsers() {
        log.info("Getting all orders");
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        log.info("Getting order by id {}", id);
        return orderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public void updateOrder(@PathVariable Long id, @RequestBody OrderDTO orderDTO) {
        log.info("Updating order {}", orderDTO);
        orderService.updateOrder(id, orderDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        log.info("Deleting user {}", id);
        orderService.deleteOrder(id);
    }
}

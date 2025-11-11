package com.hunkyhsu.springdemo.controller;

import com.hunkyhsu.springdemo.dto.OrderDTO;
import com.hunkyhsu.springdemo.entity.Order;
import com.hunkyhsu.springdemo.result.Result;
import com.hunkyhsu.springdemo.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
@CrossOrigin
@Slf4j
@Tag(name = "Order Management", description = "APIs for managing orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "Create order", description = "Create a order")
    public Result createOrder(@RequestBody OrderDTO orderDTO) {
        log.info("Creating order {}", orderDTO);
        orderService.createOrder(orderDTO);
        return Result.success();
    }

    @GetMapping
    @Operation(summary = "Get all orders", description = "Get all orders")
    public Result<List<Order>> getAllOrders() {
        log.info("Getting all orders");
        return Result.success(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by id", description = "Get order by its id from the table")
    public Result<Order> getOrderById(@PathVariable Long id) {
        log.info("Getting order by id {}", id);
        return Result.success(orderService.getOrderById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update order", description = "Update a order")
    public Result updateOrder(@PathVariable Long id, @RequestBody OrderDTO orderDTO) {
        log.info("Updating order {}", orderDTO);
        orderService.updateOrder(id, orderDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete order", description = "Delete a order")
    public Result deleteOrder(@PathVariable Long id) {
        log.info("Deleting user {}", id);
        orderService.deleteOrder(id);
        return Result.success();
    }
}

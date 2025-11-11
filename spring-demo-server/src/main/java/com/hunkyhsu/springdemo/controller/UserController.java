package com.hunkyhsu.springdemo.controller;

import com.github.pagehelper.PageInfo;
import com.hunkyhsu.springdemo.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.dto.UserPageQueryDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
@CrossOrigin
@Slf4j
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Create user", description = "Add a new user to the table")
    public Result createUser(@RequestBody UserDTO userDTO) {
        log.info("Creating user {}", userDTO);
        userService.createUser(userDTO);
        return Result.success();
    }

    @GetMapping
    @Operation(summary = "Get all users", description = "Get all users from the table")
    public Result<List<User>> getAllUsers() {
        log.info("Getting all users");
        return Result.success(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by id", description = "Get a user by its id from the table")
    public Result<User> getUserById(@PathVariable Long id) {
        log.info("Getting user by id {}", id);
        return Result.success(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update a user from the table")
    public Result updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        log.info("Updating user {}", userDTO);
        userService.updateUser(id, userDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete a user from the table")
    public void deleteUser(@PathVariable Long id) {
        log.info("Deleting user {}", id);
        userService.deleteUser(id);
    }

    @GetMapping("/page")
    @Operation(summary = "Page query users", description = "Page query the table")
    public Result<PageInfo<User>> pageQuery(UserPageQueryDTO userPageQueryDTO) {
        log.info("Page Querying of users {}", userPageQueryDTO);
        log.info("Page: {}, PageSize: {}", userPageQueryDTO.getPage(), userPageQueryDTO.getPageSize());
        return Result.success(userService.pageQuery(userPageQueryDTO));
    }

//    @GetMapping("/high-payers")
//    public List<User> getHighPayers(@RequestParam Double minAmount) {
//        return userService.getHighPayingUsers(minAmount);
//    }

}

package com.hunkyhsu.springdemo.controller;

import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
@CrossOrigin
@Slf4j
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public void createUser(@RequestBody UserDTO userDTO) {
        log.info("Creating user {}", userDTO);
        userService.createUser(userDTO);
    }

    @GetMapping
    public List<User> getAllUsers() {
        log.info("Getting all users");
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        log.info("Getting user by id {}", id);
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public void updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        log.info("Updating user {}", userDTO);
        userService.updateUser(id, userDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        log.info("Deleting user {}", id);
        userService.deleteUser(id);
    }

//    @GetMapping("/high-payers")
//    public List<User> getHighPayers(@RequestParam Double minAmount) {
//        return userService.getHighPayingUsers(minAmount);
//    }

}

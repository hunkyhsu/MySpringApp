package com.hunkyhsu.springdemo.service;

import com.hunkyhsu.springdemo.dto.UserDTO;
import com.hunkyhsu.springdemo.dto.UserLoginDTO;
import com.hunkyhsu.springdemo.entity.User;
import com.hunkyhsu.springdemo.enumeration.Gender;
import com.hunkyhsu.springdemo.mapper.UserMapper;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Unit Test for user service.
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceTests {
    @Mock
    private UserMapper userMapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserService userService;

    @Test
    public void testLoginSuccess() {
        // request
        UserLoginDTO loginDTO = new UserLoginDTO();
        loginDTO.setUsername("alice");
        loginDTO.setPassword("123456");
        // response
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("alice");
        mockUser.setPassword("123456");

        when(userMapper.getUserByUsername("alice")).thenReturn(mockUser);
        when(passwordEncoder.matches("123456", mockUser.getPassword())).thenReturn(true);

        User result = userService.login(loginDTO);

        assertNotNull(result);
        assertEquals("alice", result.getUsername());
        // Confirms mocks were called exactly once
        verify(userMapper, times(1)).getUserByUsername("alice");
        verify(passwordEncoder, times(1)).matches("123456", "$2a$10$encodedPassword");
    }


}

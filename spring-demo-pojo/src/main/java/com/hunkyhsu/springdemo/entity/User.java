package com.hunkyhsu.springdemo.entity;

import com.hunkyhsu.springdemo.enumeration.Gender;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"password", "phone"})
@EqualsAndHashCode(exclude = "password")
//Entity representing the users table
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private Gender gender;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}

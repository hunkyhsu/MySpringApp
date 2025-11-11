package com.hunkyhsu.springdemo.entity;

import com.hunkyhsu.springdemo.enumeration.Gender;
import lombok.*;

import java.time.LocalDateTime;

/**
 * The type User.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"password", "phone"})
@EqualsAndHashCode(exclude = "password")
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

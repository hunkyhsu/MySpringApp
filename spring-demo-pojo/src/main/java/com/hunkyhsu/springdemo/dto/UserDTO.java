package com.hunkyhsu.springdemo.dto;

import com.hunkyhsu.springdemo.enumeration.Gender;
import lombok.*;

/**
 * The type User DTO.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private Gender gender;

}

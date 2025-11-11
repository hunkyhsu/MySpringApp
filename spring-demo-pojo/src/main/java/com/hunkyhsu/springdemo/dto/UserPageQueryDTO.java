package com.hunkyhsu.springdemo.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * The type User page query DTO.
 */
@Getter
@Setter
public class UserPageQueryDTO {
    private int page = 1;
    private int pageSize = 5;
}

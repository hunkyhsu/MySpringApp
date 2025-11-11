package com.hunkyhsu.springdemo.dto;

import com.hunkyhsu.springdemo.enumeration.PayStatus;
import lombok.*;

import java.math.BigDecimal;

/**
 * The type Order DTO.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private Long userId;
    private PayStatus payStatus;
    private BigDecimal amount;
    private String remark;
}

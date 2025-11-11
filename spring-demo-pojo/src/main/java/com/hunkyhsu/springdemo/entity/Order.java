package com.hunkyhsu.springdemo.entity;

import com.hunkyhsu.springdemo.enumeration.PayStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * The type Order.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private Long userId;
    private PayStatus payStatus;
    private BigDecimal amount;
    private String remark;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

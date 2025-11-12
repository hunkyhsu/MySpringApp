package com.hunkyhsu.springdemo.handler;

import com.hunkyhsu.springdemo.constant.MessageConstant;
import com.hunkyhsu.springdemo.exception.BaseException;
import com.hunkyhsu.springdemo.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /**
     * 捕获业务异常
     * @param ex exception
     * @return error result
     */
    @ExceptionHandler
    public Result exceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage());
        return Result.error(500, ex.getMessage());
    }
    /**
     * 捕获SQL异常
     * @param ex exception
     * @return error result
     */
    @ExceptionHandler
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex){
        String msg = ex.getMessage();
        if (msg.contains("Duplicate entry")) {
            String[] split = msg.split(" ");
            String username = split[2];
            return Result.error(500, username + MessageConstant.USERNAME_EXIST);
        }
        else{
            return Result.error(500, MessageConstant.UNKNOWN_ERROR);}
    }
}

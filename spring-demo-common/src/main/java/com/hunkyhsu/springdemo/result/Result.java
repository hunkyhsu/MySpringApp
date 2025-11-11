package com.hunkyhsu.springdemo.result;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Common Result Type For All Response.
 *
 * @param <T> the type parameter
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//
public class Result<T> {

    private Boolean success;
    private int code;
    private String message;
    private T data;

    /**
     * Success result.
     *
     * @param <T>  the type parameter
     * @param data the data
     * @return the result
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(true, 200, "success", data);
    }

    /**
     * Success result.
     *
     * @param <T> the type parameter
     * @return the result
     */
    public static <T> Result<T> success() {
        return new Result<>(true, 200, "success", null);
    }

    /**
     * Error result.
     *
     * @param <T>     the type parameter
     * @param code    the code
     * @param message the message
     * @return the result
     */
    public static <T> Result<T> error(int code, String message) {
        return new Result<>(false, code, message, null);
    }

}
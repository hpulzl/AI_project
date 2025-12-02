package com.runnercalendar.util;

import lombok.Data;

import java.io.Serializable;

/**
 * API响应结果统一封装类
 * 所有Controller接口返回统一使用此对象封装
 * @author RunnerCalendar
 */
@Data
public class Result<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 响应状态码
     * 200：成功
     * 400：请求参数错误
     * 401：未授权
     * 403：禁止访问
     * 404：资源不存在
     * 500：服务器内部错误
     */
    private Integer code;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 响应数据
     */
    private T data;
    
    /**
     * 构造函数
     */
    public Result() {
    }
    
    /**
     * 构造函数
     * @param code 状态码
     * @param message 消息
     * @param data 数据
     */
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    
    /**
     * 成功响应
     * @param data 数据
     * @return Result对象
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }
    
    /**
     * 成功响应（无数据）
     * @return Result对象
     */
    public static <T> Result<T> success() {
        return new Result<>(200, "success", null);
    }
    
    /**
     * 错误响应
     * @param code 错误码
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }
    
    /**
     * 业务错误响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> businessError(String message) {
        return new Result<>(400, message, null);
    }
    
    /**
     * 资源不存在响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> notFound(String message) {
        return new Result<>(404, message, null);
    }
}
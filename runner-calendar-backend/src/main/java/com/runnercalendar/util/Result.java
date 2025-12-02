package com.runnercalendar.util;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果类
 * 所有API接口返回统一使用此类封装
 * @author RunnerCalendar
 */
@Data
public class Result<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 成功状态码
     */
    public static final Integer SUCCESS_CODE = 0;
    
    /**
     * 系统级错误：参数错误
     */
    public static final Integer PARAM_ERROR_CODE = 10001;
    
    /**
     * 系统级错误：未授权
     */
    public static final Integer UNAUTHORIZED_CODE = 10002;
    
    /**
     * 系统级错误：禁止访问
     */
    public static final Integer FORBIDDEN_CODE = 10003;
    
    /**
     * 业务级错误：资源不存在
     */
    public static final Integer NOT_FOUND_CODE = 20001;
    
    /**
     * 系统级错误：服务器内部错误
     */
    public static final Integer SERVER_ERROR_CODE = 10004;
    
    /**
     * 状态码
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
     * 默认构造函数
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
     * @param data 响应数据
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(SUCCESS_CODE, "操作成功", data);
    }
    
    /**
     * 成功响应（无数据）
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> success() {
        return new Result<>(SUCCESS_CODE, "操作成功", null);
    }
    
    /**
     * 错误响应
     * @param code 错误码
     * @param message 错误消息
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> fail(Integer code, String message) {
        return new Result<>(code, message, null);
    }
    
    /**
     * 参数错误响应
     * @param message 错误消息
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> paramError(String message) {
        return new Result<>(PARAM_ERROR_CODE, message, null);
    }
    
    /**
     * 资源不存在响应
     * @param message 错误消息
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> notFound(String message) {
        return new Result<>(NOT_FOUND_CODE, message, null);
    }
    
    /**
     * 服务器内部错误响应
     * @param message 错误消息
     * @param <T> 数据类型
     * @return Result对象
     */
    public static <T> Result<T> serverError(String message) {
        return new Result<>(SERVER_ERROR_CODE, message, null);
    }
}
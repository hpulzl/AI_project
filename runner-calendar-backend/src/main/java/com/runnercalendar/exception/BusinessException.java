package com.runnercalendar.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 业务异常类
 * 用于处理业务逻辑中的异常情况
 * @author RunnerCalendar
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BusinessException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 错误码（字符串形式）
     */
    private String errorCode;
    
    /**
     * HTTP状态码（整数形式）
     */
    private Integer code;
    
    /**
     * 构造函数
     * @param message 错误消息
     */
    public BusinessException(String message) {
        super(message);
        this.errorCode = "BUSINESS_ERROR";
        this.code = 10001; // 默认参数错误（使用业务错误码，避免与HTTP状态码冲突）
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param errorCode 错误码
     */
    public BusinessException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.code = 10001; // 默认参数错误（使用业务错误码）
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param code HTTP状态码
     */
    public BusinessException(String message, Integer code) {
        super(message);
        this.errorCode = "BUSINESS_ERROR";
        this.code = code;
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param errorCode 错误码
     * @param code HTTP状态码
     */
    public BusinessException(String message, String errorCode, Integer code) {
        super(message);
        this.errorCode = errorCode;
        this.code = code;
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param cause 异常原因
     */
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "BUSINESS_ERROR";
        this.code = 10001; // 默认参数错误（使用业务错误码）
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param errorCode 错误码
     * @param cause 异常原因
     */
    public BusinessException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.code = 10001; // 默认参数错误（使用业务错误码）
    }
    
    /**
     * 构造函数
     * @param message 错误消息
     * @param errorCode 错误码
     * @param code HTTP状态码
     * @param cause 异常原因
     */
    public BusinessException(String message, String errorCode, Integer code, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.code = code;
    }
    
    /**
     * 获取错误状态码（兼容方法）
     * @return 状态码
     */
    public Integer getCode() {
        return this.code;
    }
}
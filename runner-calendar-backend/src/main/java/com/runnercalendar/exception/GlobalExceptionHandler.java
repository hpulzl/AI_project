package com.runnercalendar.exception;

import com.runnercalendar.util.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 * 统一处理所有Controller层抛出的异常
 * @author RunnerCalendar
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
    /**
     * 处理业务异常
     * @param e BusinessException对象
     * @param request HttpServletRequest对象
     * @return 统一的响应结果
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseBody
    public Result<?> handleBusinessException(BusinessException e, HttpServletRequest request) {
        // 记录业务异常日志
        System.err.println("业务异常: " + e.getMessage() + ", 错误码: " + e.getErrorCode());
        
        // 返回业务异常对应的错误响应
        // 使用业务错误码，避免与HTTP状态码冲突
        return Result.fail(e.getCode(), e.getMessage());
    }
    
    /**
     * 处理非法参数异常
     * @param e IllegalArgumentException对象
     * @param request HttpServletRequest对象
     * @return 统一的响应结果
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public Result<?> handleIllegalArgumentException(IllegalArgumentException e, HttpServletRequest request) {
        // 记录非法参数异常日志
        System.err.println("参数异常: " + e.getMessage());
        
        // 返回参数错误响应
        return Result.fail(Result.PARAM_ERROR_CODE, e.getMessage());
    }
    
    /**
     * 处理其他所有未捕获的异常
     * @param e Exception对象
     * @param request HttpServletRequest对象
     * @return 统一的响应结果
     */
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result<?> handleException(Exception e, HttpServletRequest request) {
        // 记录系统异常日志
        System.err.println("系统异常: " + e.getMessage());
        e.printStackTrace();
        
        // 返回系统错误响应
        return Result.serverError("系统内部错误，请稍后重试");
    }
}
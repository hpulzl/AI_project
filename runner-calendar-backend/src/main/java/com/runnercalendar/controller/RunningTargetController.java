package com.runnercalendar.controller;

import com.runnercalendar.entity.RunningTarget;
import com.runnercalendar.service.RunningTargetService;
import com.runnercalendar.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 跑步目标控制器
 * 处理跑步目标相关的HTTP请求
 * @author RunnerCalendar
 */
@RestController
@RequestMapping("/api/running-target")
public class RunningTargetController {
    
    @Autowired
    private RunningTargetService runningTargetService;
    
    /**
     * 获取跑者的目标状态
     * @param runnerId 跑者ID
     * @param year 年份
     * @param month 月份（1-12）
     * @return 跑者的目标状态
     */
    @GetMapping("/status")
    public Result<RunningTarget> getTargetStatus(
            @RequestParam("runnerId") Long runnerId,
            @RequestParam("year") Integer year,
            @RequestParam("month") Integer month) {
        
        // 调用服务层获取目标状态
        RunningTarget runningTarget = runningTargetService.getTargetStatus(runnerId, year, month);
        
        // 返回统一格式的响应
        return Result.success(runningTarget);
    }
    
    /**
     * 保存或更新跑步目标
     * @param runningTarget 跑步目标
     * @return 保存或更新后的跑步目标
     */
    @GetMapping("/save")
    public Result<RunningTarget> saveOrUpdateRunningTarget(RunningTarget runningTarget) {
        
        // 调用服务层保存或更新跑步目标
        RunningTarget updatedTarget = runningTargetService.saveOrUpdateRunningTarget(runningTarget);
        
        // 返回统一格式的响应
        return Result.success(updatedTarget);
    }
    
    /**
     * 根据ID获取跑步目标
     * @param id 跑步目标ID
     * @return 跑步目标
     */
    @GetMapping("/{id}")
    public Result<RunningTarget> getRunningTargetById(@RequestParam("id") Long id) {
        
        // 调用服务层获取跑步目标
        RunningTarget runningTarget = runningTargetService.getRunningTargetById(id);
        
        // 返回统一格式的响应
        return Result.success(runningTarget);
    }
    
    /**
     * 删除跑步目标
     * @param id 跑步目标ID
     * @return 删除结果
     */
    @GetMapping("/delete")
    public Result<Boolean> deleteRunningTarget(@RequestParam("id") Long id) {
        
        // 调用服务层删除跑步目标
        boolean result = runningTargetService.deleteRunningTarget(id);
        
        // 返回统一格式的响应
        return Result.success(result);
    }
}

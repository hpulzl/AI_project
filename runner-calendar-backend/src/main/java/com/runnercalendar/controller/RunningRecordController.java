package com.runnercalendar.controller;

import com.runnercalendar.entity.RunningRecord;
import com.runnercalendar.service.RunningRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * 跑步记录控制器
 * 处理跑步记录相关的HTTP请求
 * @author RunnerCalendar
 */
@RestController
@RequestMapping("/api/running-record")
public class RunningRecordController {
    
    @Autowired
    private RunningRecordService runningRecordService;
    
    /**
     * 保存跑步记录
     * @param runningRecord 跑步记录
     * @return 保存后的跑步记录
     */
    @PostMapping
    public RunningRecord saveRunningRecord(@RequestBody RunningRecord runningRecord) {
        return runningRecordService.saveRunningRecord(runningRecord);
    }
    
    /**
     * 根据跑者ID和日期范围查询跑步记录
     * @param runnerId 跑者ID
     * @param startDate 开始日期（格式：yyyy-MM-dd）
     * @param endDate 结束日期（格式：yyyy-MM-dd）
     * @return 跑步记录列表
     */
    @GetMapping("/runner/{runnerId}/range")
    public List<RunningRecord> getRunningRecordsByDateRange(@PathVariable Long runnerId, 
                                                           @RequestParam String startDate, 
                                                           @RequestParam String endDate) {
        // 转换日期格式
        LocalDateTime start = LocalDate.parse(startDate).atStartOfDay();
        LocalDateTime end = LocalDate.parse(endDate).atTime(LocalTime.MAX);
        return runningRecordService.getRunningRecordsByRunnerIdAndDateRange(runnerId, start, end);
    }
    
    /**
     * 根据跑者ID获取统计数据（默认最近30天）
     * @param runnerId 跑者ID
     * @return 统计数据Map
     */
    @GetMapping("/runner/{runnerId}/stats")
    public Map<String, Object> getRunnerStats(@PathVariable Long runnerId) {
        // 默认统计最近30天的数据
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(30);
        return getRunnerStatsByDateRange(runnerId, startDate.toString(), endDate.toString());
    }
    
    /**
     * 根据跑者ID和日期范围获取统计数据
     * @param runnerId 跑者ID
     * @param startDate 开始日期（格式：yyyy-MM-dd，可选）
     * @param endDate 结束日期（格式：yyyy-MM-dd，可选）
     * @return 统计数据Map
     */
    @GetMapping("/runner/{runnerId}/stats/range")
    public Map<String, Object> getRunnerStatsByDateRange(@PathVariable Long runnerId, 
                                                        @RequestParam(required = false) String startDate, 
                                                        @RequestParam(required = false) String endDate) {
        // 如果没有提供日期范围，默认统计最近30天
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(30);
        
        if (startDate != null) {
            start = LocalDate.parse(startDate);
        }
        if (endDate != null) {
            end = LocalDate.parse(endDate);
        }
        
        LocalDateTime startTime = start.atStartOfDay();
        LocalDateTime endTime = end.atTime(LocalTime.MAX);
        return runningRecordService.getRunnerStatsByDateRange(runnerId, startTime, endTime);
    }
}
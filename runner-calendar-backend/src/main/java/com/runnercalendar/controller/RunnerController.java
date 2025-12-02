package com.runnercalendar.controller;

import com.runnercalendar.entity.RunnerInfo;
import com.runnercalendar.service.RunnerInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 跑者信息控制器
 * 处理跑者信息相关的HTTP请求
 * @author RunnerCalendar
 */
@RestController
@RequestMapping("/api/runner")
public class RunnerController {
    
    @Autowired
    private RunnerInfoService runnerInfoService;
    
    /**
     * 保存跑者信息
     * @param runnerInfo 跑者信息
     * @return 保存后的跑者信息
     */
    @PostMapping
    public RunnerInfo saveRunnerInfo(@RequestBody RunnerInfo runnerInfo) {
        return runnerInfoService.saveRunnerInfo(runnerInfo);
    }
    
    /**
     * 获取所有跑者信息
     * @return 跑者信息列表
     */
    @GetMapping
    public List<RunnerInfo> getAllRunnerInfo() {
        return runnerInfoService.getAllRunnerInfo();
    }
    
    /**
     * 根据ID获取跑者信息
     * @param id 跑者ID
     * @return 跑者信息
     */
    @GetMapping("/{id}")
    public RunnerInfo getRunnerInfoById(@PathVariable Long id) {
        return runnerInfoService.getRunnerInfoById(id);
    }
}
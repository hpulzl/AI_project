package com.runnercalendar.controller;

import com.runnercalendar.entity.TrainingPlan;
import com.runnercalendar.exception.BusinessException;
import com.runnercalendar.service.TrainingPlanService;
import com.runnercalendar.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

/**
 * 训练计划控制器
 * 处理训练计划相关的HTTP请求
 * @author RunnerCalendar
 */
@RestController
@RequestMapping("/api/training-plan")
public class TrainingPlanController {
    
    @Autowired
    private TrainingPlanService trainingPlanService;
    
    /**
     * 根据跑者ID生成训练计划
     * @param request 请求参数，包含runnerId
     * @return 生成的训练计划
     */
    @PostMapping
    public Result<TrainingPlan> generateTrainingPlan(@RequestBody Map<String, Long> request) {
        Long runnerId = request.get("runnerId");
        if (runnerId == null) {
            throw new BusinessException("跑者ID不能为空", "PARAM_ERROR", Result.PARAM_ERROR_CODE);
        }
        TrainingPlan trainingPlan = trainingPlanService.generateTrainingPlan(runnerId);
        return Result.success(trainingPlan);
    }
    
    /**
     * 根据ID获取训练计划
     * @param id 训练计划ID
     * @return 训练计划
     */
    @GetMapping("/{id}")
    public Result<TrainingPlan> getTrainingPlanById(@PathVariable Long id) {
        TrainingPlan trainingPlan = trainingPlanService.getTrainingPlanById(id);
        if (trainingPlan == null) {
            throw new BusinessException("训练计划不存在", "PLAN_NOT_FOUND", Result.NOT_FOUND_CODE);
        }
        return Result.success(trainingPlan);
    }
    
    /**
     * 根据跑者ID获取训练计划
     * @param runnerId 跑者ID
     * @return 训练计划
     */
    @GetMapping("/runner/{runnerId}")
    public Result<TrainingPlan> getTrainingPlanByRunnerId(@PathVariable Long runnerId) {
        TrainingPlan trainingPlan = trainingPlanService.getTrainingPlanByRunnerId(runnerId);
        
        if (trainingPlan != null) {
            // 如果找到训练计划，返回成功响应
            return Result.success(trainingPlan);
        } else {
            // 如果没有找到训练计划，返回友好提示
            return Result.notFound("该跑者尚未生成训练计划");
        }
    }
}
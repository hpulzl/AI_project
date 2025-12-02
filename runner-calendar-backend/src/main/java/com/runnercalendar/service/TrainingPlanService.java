package com.runnercalendar.service;

import com.runnercalendar.entity.TrainingPlan;

/**
 * 训练计划服务接口
 * 定义训练计划相关的业务逻辑
 * @author RunnerCalendar
 */
public interface TrainingPlanService {
    /**
     * 根据跑者ID生成训练计划
     * @param runnerId 跑者ID
     * @return 生成的训练计划
     */
    TrainingPlan generateTrainingPlan(Long runnerId);
    
    /**
     * 根据ID获取训练计划
     * @param id 训练计划ID
     * @return 训练计划
     */
    TrainingPlan getTrainingPlanById(Long id);
    
    /**
     * 根据跑者ID获取训练计划
     * @param runnerId 跑者ID
     * @return 训练计划，如果不存在则返回null
     */
    TrainingPlan getTrainingPlanByRunnerId(Long runnerId);
}
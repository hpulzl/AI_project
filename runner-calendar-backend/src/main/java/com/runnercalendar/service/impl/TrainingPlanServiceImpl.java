package com.runnercalendar.service.impl;

import com.runnercalendar.entity.RunnerInfo;
import com.runnercalendar.entity.TrainingDay;
import com.runnercalendar.entity.TrainingPlan;
import com.runnercalendar.mapper.TrainingDayMapper;
import com.runnercalendar.mapper.TrainingPlanMapper;
import com.runnercalendar.service.RunnerInfoService;
import com.runnercalendar.service.TrainingPlanService;
import com.runnercalendar.util.TrainingPlanGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 训练计划服务实现类
 * 实现训练计划相关的业务逻辑
 * @author RunnerCalendar
 */
@Service
public class TrainingPlanServiceImpl implements TrainingPlanService {
    
    @Autowired
    private TrainingPlanMapper trainingPlanMapper;
    
    @Autowired
    private TrainingDayMapper trainingDayMapper;
    
    @Autowired
    private RunnerInfoService runnerInfoService;
    
    @Autowired
    private TrainingPlanGenerator trainingPlanGenerator;
    
    @Override
    @Transactional
    public TrainingPlan generateTrainingPlan(Long runnerId) {
        // 获取跑者信息
        RunnerInfo runnerInfo = runnerInfoService.getRunnerInfoById(runnerId);
        if (runnerInfo == null) {
            throw new RuntimeException("跑者信息不存在");
        }
        
        // 生成训练计划
        TrainingPlan trainingPlan = trainingPlanGenerator.generatePlan(runnerInfo);
        
        // 保存训练计划
        trainingPlanMapper.insert(trainingPlan);
        
        // 保存训练日
        List<TrainingDay> trainingDays = trainingPlan.getTrainingDays();
        for (TrainingDay trainingDay : trainingDays) {
            trainingDay.setPlanId(trainingPlan.getId());
            trainingDayMapper.insert(trainingDay);
        }
        
        return trainingPlan;
    }
    
    @Override
    public TrainingPlan getTrainingPlanById(Long id) {
        // 查询训练计划
        TrainingPlan trainingPlan = trainingPlanMapper.selectById(id);
        if (trainingPlan != null) {
            // 查询训练日列表
            List<TrainingDay> trainingDays = trainingDayMapper.selectByPlanId(id);
            trainingPlan.setTrainingDays(trainingDays);
        }
        return trainingPlan;
    }
    
    @Override
    public TrainingPlan getTrainingPlanByRunnerId(Long runnerId) {
        // 根据跑者ID查询训练计划列表
        List<TrainingPlan> trainingPlans = trainingPlanMapper.selectByRunnerId(runnerId);
        if (trainingPlans != null && !trainingPlans.isEmpty()) {
            // 获取最新的训练计划（列表已按create_time降序排列，取第一个）
            TrainingPlan trainingPlan = trainingPlans.get(0);
            // 查询训练日列表
            List<TrainingDay> trainingDays = trainingDayMapper.selectByPlanId(trainingPlan.getId());
            trainingPlan.setTrainingDays(trainingDays);
            return trainingPlan;
        } else {
            // 如果没有找到训练计划，输出友好提示
            System.out.println("未找到ID为" + runnerId + "的跑者的训练计划");
            return null;
        }
    }
}
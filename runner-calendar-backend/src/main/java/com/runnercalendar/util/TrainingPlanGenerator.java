package com.runnercalendar.util;

import com.runnercalendar.entity.RunnerInfo;
import com.runnercalendar.entity.TrainingDay;
import com.runnercalendar.entity.TrainingPlan;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 训练计划生成器
 * 根据跑者信息生成个性化训练计划
 * @author RunnerCalendar
 */
@Component
public class TrainingPlanGenerator {
    
    /**
     * 根据跑者信息生成训练计划
     * @param runnerInfo 跑者信息
     * @return 生成的训练计划
     */
    public TrainingPlan generatePlan(RunnerInfo runnerInfo) {
        TrainingPlan plan = new TrainingPlan();
        plan.setRunnerId(runnerInfo.getId());
        plan.setPlanName("个性化训练计划");
        
        // 根据目标完成时间计算训练周期
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = calculateEndDate(startDate, runnerInfo.getTargetCompletionTime());
        plan.setStartDate(startDate);
        plan.setEndDate(endDate);
        
        // 生成训练日列表
        List<TrainingDay> trainingDays = generateTrainingDays(runnerInfo, startDate, endDate);
        plan.setTrainingDays(trainingDays);
        
        return plan;
    }
    
    /**
     * 根据目标完成时间计算结束日期
     * @param startDate 开始日期
     * @param targetCompletionTime 目标完成时间
     * @return 结束日期
     */
    private LocalDate calculateEndDate(LocalDate startDate, String targetCompletionTime) {
        switch (targetCompletionTime) {
            case "3个月":
                return startDate.plusMonths(3);
            case "6个月":
                return startDate.plusMonths(6);
            case "一年内":
                return startDate.plusYears(1);
            default:
                return startDate.plusMonths(3);
        }
    }
    
    /**
     * 生成训练日列表
     * @param runnerInfo 跑者信息
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 训练日列表
     */
    private List<TrainingDay> generateTrainingDays(RunnerInfo runnerInfo, LocalDate startDate, LocalDate endDate) {
        List<TrainingDay> trainingDays = new ArrayList<>();
        
        // 计算每周跑步次数
        int weeklyFrequency = runnerInfo.getWeeklyFrequency();
        // 计算每天平均跑量
        double dailyMileage = runnerInfo.getMonthlyMileage() / 30.0;
        
        LocalDate currentDate = startDate;
        int dayCount = 0;
        
        while (!currentDate.isAfter(endDate)) {
            TrainingDay trainingDay = new TrainingDay();
            trainingDay.setTrainingDate(currentDate);
            
            // 根据每周频率安排训练日和休息日
            if (dayCount % 7 < weeklyFrequency) {
                // 训练日
                String trainingType = getTrainingType(dayCount, weeklyFrequency);
                trainingDay.setTrainingType(trainingType);
                trainingDay.setDistance(calculateDistance(trainingType, dailyMileage));
                trainingDay.setPace(calculatePace(trainingType, runnerInfo));
                trainingDay.setNotes(getTrainingNotes(trainingType));
            } else {
                // 休息日
                trainingDay.setTrainingType("REST");
                trainingDay.setDistance(0.0);
                trainingDay.setNotes("休息日，建议进行拉伸或交叉训练");
            }
            
            trainingDay.setIsCompleted(false);
            trainingDays.add(trainingDay);
            
            currentDate = currentDate.plusDays(1);
            dayCount++;
        }
        
        return trainingDays;
    }
    
    /**
     * 获取训练类型
     * @param dayCount 天数计数
     * @param weeklyFrequency 每周跑步次数
     * @return 训练类型
     */
    private String getTrainingType(int dayCount, int weeklyFrequency) {
        // 简单的训练类型轮换逻辑，可以根据实际需求调整
        String[] types = {"E", "M", "T", "I", "R"};
        return types[dayCount % weeklyFrequency % types.length];
    }
    
    /**
     * 计算训练距离
     * @param trainingType 训练类型
     * @param dailyMileage 每天平均跑量
     * @return 训练距离（公里）
     */
    private double calculateDistance(String trainingType, double dailyMileage) {
        // 根据训练类型调整距离
        switch (trainingType) {
            case "E":
                return dailyMileage * 1.2;
            case "M":
                return dailyMileage * 1.5;
            case "T":
                return dailyMileage * 0.8;
            case "I":
                return dailyMileage * 0.6;
            case "R":
                return dailyMileage * 0.5;
            default:
                return dailyMileage;
        }
    }
    
    /**
     * 计算配速
     * @param trainingType 训练类型
     * @param runnerInfo 跑者信息
     * @return 配速（MM:SS/KM）
     */
    private String calculatePace(String trainingType, RunnerInfo runnerInfo) {
        // 根据训练类型和跑者成绩计算配速
        // 这里使用简单的逻辑，实际应用中可以根据更复杂的算法计算
        switch (trainingType) {
            case "E":
                return "05:30";
            case "M":
                return "04:50";
            case "T":
                return "04:20";
            case "I":
                return "03:50";
            case "R":
                return "03:30";
            default:
                return "05:00";
        }
    }
    
    /**
     * 获取训练备注
     * @param trainingType 训练类型
     * @return 训练备注
     */
    private String getTrainingNotes(String trainingType) {
        Map<String, String> notesMap = new HashMap<>();
        notesMap.put("E", "轻松跑，保持舒适的呼吸节奏");
        notesMap.put("M", "马拉松配速跑，模拟比赛节奏");
        notesMap.put("T", "阈值跑，提高乳酸阈值");
        notesMap.put("I", "间歇跑，提高最大摄氧量");
        notesMap.put("R", "重复跑，提高跑步效率");
        return notesMap.getOrDefault(trainingType, "");
    }
}
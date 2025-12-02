package com.runnercalendar.service.impl;

import com.runnercalendar.entity.RunningRecord;
import com.runnercalendar.mapper.RunningRecordMapper;
import com.runnercalendar.service.RunningRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 跑步记录服务实现类
 * 实现跑步记录相关的业务逻辑
 * @author RunnerCalendar
 */
@Service
public class RunningRecordServiceImpl implements RunningRecordService {
    
    @Autowired
    private RunningRecordMapper runningRecordMapper;
    
    @Override
    public RunningRecord saveRunningRecord(RunningRecord runningRecord) {
        // 如果跑步记录已存在，则更新；否则，插入
        if (runningRecord.getId() != null) {
            runningRecordMapper.updateById(runningRecord);
        } else {
            // 设置记录日期为当前时间
            if (runningRecord.getRecordDate() == null) {
                runningRecord.setRecordDate(LocalDateTime.now());
            }
            runningRecordMapper.insert(runningRecord);
        }
        return runningRecord;
    }
    
    @Override
    public List<RunningRecord> getRunningRecordsByRunnerIdAndDateRange(Long runnerId, LocalDateTime startDate, LocalDateTime endDate) {
        // 根据跑者ID和日期范围查询跑步记录
        return runningRecordMapper.selectByRunnerIdAndDateRange(runnerId, startDate, endDate);
    }
    
    @Override
    public Map<String, Object> getRunnerStatsByDateRange(Long runnerId, LocalDateTime startDate, LocalDateTime endDate) {
        Map<String, Object> stats = new HashMap<>();
        
        // 查询总距离
        Double totalDistance = runningRecordMapper.selectTotalDistanceByRunnerIdAndDateRange(runnerId, startDate, endDate);
        stats.put("totalDistance", totalDistance != null ? totalDistance : 0.0);
        
        // 查询总跑步次数
        Integer totalRuns = runningRecordMapper.selectTotalRunsByRunnerIdAndDateRange(runnerId, startDate, endDate);
        stats.put("totalRuns", totalRuns != null ? totalRuns : 0);
        
        // 查询最长跑步距离
        Double longestRun = runningRecordMapper.selectLongestRunByRunnerIdAndDateRange(runnerId, startDate, endDate);
        stats.put("longestRun", longestRun != null ? longestRun : 0.0);
        
        // 查询总持续时间
        Integer totalDuration = runningRecordMapper.selectTotalDurationByRunnerIdAndDateRange(runnerId, startDate, endDate);
        stats.put("totalDuration", totalDuration != null ? totalDuration : 0);
        
        // 查询所有跑步记录，用于计算平均配速和平均心率
        List<RunningRecord> records = runningRecordMapper.selectByRunnerIdAndDateRange(runnerId, startDate, endDate);
        
        // 计算平均心率
        double avgHeartRate = 0;
        if (records.size() > 0) {
            int totalHeartRate = 0;
            int validHeartRateCount = 0;
            for (RunningRecord record : records) {
                if (record.getHeartRate() != null) {
                    totalHeartRate += record.getHeartRate();
                    validHeartRateCount++;
                }
            }
            if (validHeartRateCount > 0) {
                avgHeartRate = totalHeartRate / (double) validHeartRateCount;
            }
        }
        stats.put("averageHeartRate", avgHeartRate);
        
        // 计算平均配速（这里简化处理，实际应该根据距离和时间计算）
        String averagePace = "--:--";
        if (records.size() > 0 && totalDistance != null && totalDistance > 0 && totalDuration != null && totalDuration > 0) {
            // 计算总时间（分钟）
            double totalMinutes = totalDuration / 60.0;
            // 计算平均配速（分钟/公里）
            double paceMinutesPerKm = totalMinutes / totalDistance;
            // 转换为 MM:SS 格式
            int minutes = (int) paceMinutesPerKm;
            int seconds = (int) ((paceMinutesPerKm - minutes) * 60);
            averagePace = String.format("%02d:%02d", minutes, seconds);
        }
        stats.put("averagePace", averagePace);
        
        return stats;
    }
}
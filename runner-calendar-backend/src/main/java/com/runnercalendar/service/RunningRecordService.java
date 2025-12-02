package com.runnercalendar.service;

import com.runnercalendar.entity.RunningRecord;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 跑步记录服务接口
 * 定义跑步记录相关的业务逻辑
 * @author RunnerCalendar
 */
public interface RunningRecordService {
    /**
     * 保存跑步记录
     * @param runningRecord 跑步记录
     * @return 保存后的跑步记录
     */
    RunningRecord saveRunningRecord(RunningRecord runningRecord);
    
    /**
     * 根据跑者ID和日期范围查询跑步记录
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 跑步记录列表
     */
    List<RunningRecord> getRunningRecordsByRunnerIdAndDateRange(Long runnerId, LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * 根据跑者ID和日期范围获取统计数据
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计数据Map
     */
    Map<String, Object> getRunnerStatsByDateRange(Long runnerId, LocalDateTime startDate, LocalDateTime endDate);
}
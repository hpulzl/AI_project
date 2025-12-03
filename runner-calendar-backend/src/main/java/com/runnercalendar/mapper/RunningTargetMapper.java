package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runnercalendar.entity.RunningTarget;

/**
 * 跑步目标Mapper接口
 * 用于数据库操作
 * @author RunnerCalendar
 */
public interface RunningTargetMapper extends BaseMapper<RunningTarget> {
    
    /**
     * 根据跑者ID、年份和月份查询跑步目标
     * @param runnerId 跑者ID
     * @param year 年份
     * @param month 月份
     * @return 跑步目标
     */
    RunningTarget selectByRunnerIdAndYearAndMonth(Long runnerId, Integer year, Integer month);
}

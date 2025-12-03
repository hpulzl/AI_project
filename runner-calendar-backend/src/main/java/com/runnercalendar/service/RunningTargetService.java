package com.runnercalendar.service;

import com.runnercalendar.entity.RunningTarget;

/**
 * 跑步目标服务接口
 * 定义跑步目标相关的业务逻辑
 * @author RunnerCalendar
 */
public interface RunningTargetService {
    
    /**
     * 根据跑者ID、年份和月份获取目标状态
     * @param runnerId 跑者ID
     * @param year 年份
     * @param month 月份（1-12）
     * @return 跑步目标状态
     */
    RunningTarget getTargetStatus(Long runnerId, Integer year, Integer month);
    
    /**
     * 保存或更新跑步目标
     * @param runningTarget 跑步目标
     * @return 保存或更新后的跑步目标
     */
    RunningTarget saveOrUpdateRunningTarget(RunningTarget runningTarget);
    
    /**
     * 删除跑步目标
     * @param id 跑步目标ID
     * @return 是否删除成功
     */
    boolean deleteRunningTarget(Long id);
    
    /**
     * 根据ID获取跑步目标
     * @param id 跑步目标ID
     * @return 跑步目标
     */
    RunningTarget getRunningTargetById(Long id);
}

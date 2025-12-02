package com.runnercalendar.service;

import com.runnercalendar.entity.RunnerInfo;
import java.util.List;

/**
 * 跑者信息服务接口
 * 定义跑者信息相关的业务逻辑
 * @author RunnerCalendar
 */
public interface RunnerInfoService {
    /**
     * 保存跑者信息
     * @param runnerInfo 跑者信息
     * @return 保存后的跑者信息
     */
    RunnerInfo saveRunnerInfo(RunnerInfo runnerInfo);
    
    /**
     * 根据ID获取跑者信息
     * @param id 跑者ID
     * @return 跑者信息
     */
    RunnerInfo getRunnerInfoById(Long id);
    
    /**
     * 获取所有跑者信息
     * @return 跑者信息列表
     */
    List<RunnerInfo> getAllRunnerInfo();
}
package com.runnercalendar.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.runnercalendar.entity.RunningTarget;
import com.runnercalendar.mapper.RunningTargetMapper;
import com.runnercalendar.service.RunningTargetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 跑步目标服务实现类
 * 实现跑步目标相关的业务逻辑
 * @author RunnerCalendar
 */
@Service
public class RunningTargetServiceImpl implements RunningTargetService {
    
    @Autowired
    private RunningTargetMapper runningTargetMapper;
    
    /**
     * 根据跑者ID、年份和月份获取目标状态
     * @param runnerId 跑者ID
     * @param year 年份
     * @param month 月份（1-12）
     * @return 跑步目标状态
     */
    @Override
    public RunningTarget getTargetStatus(Long runnerId, Integer year, Integer month) {
        // 使用QueryWrapper构建查询条件
        QueryWrapper<RunningTarget> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("runner_id", runnerId)
                   .eq("year", year)
                   .eq("month", month);
        
        // 查询跑步目标
        RunningTarget runningTarget = runningTargetMapper.selectOne(queryWrapper);
        
        // 如果没有查询到跑步目标，创建一个默认的跑步目标
        if (runningTarget == null) {
            runningTarget = new RunningTarget();
            runningTarget.setRunnerId(runnerId);
            runningTarget.setYear(year);
            runningTarget.setMonth(month);
            runningTarget.setTargetMileage(50.0); // 默认目标里程为50公里
            runningTarget.setCurrentMileage(0.0);
            runningTarget.setIsCompleted(false);
            
            // 保存到数据库
            runningTargetMapper.insert(runningTarget);
        }
        
        return runningTarget;
    }
    
    @Override
    public RunningTarget saveOrUpdateRunningTarget(RunningTarget runningTarget) {
        // 使用MyBatis Plus的insertOrUpdate方法保存或更新跑步目标
        if (runningTarget.getId() != null) {
            // 如果id不为null，执行更新操作
            runningTargetMapper.updateById(runningTarget);
        } else {
            // 如果id为null，执行插入操作
            runningTargetMapper.insert(runningTarget);
        }
        return runningTarget;
    }
    
    @Override
    public boolean deleteRunningTarget(Long id) {
        // 使用MyBatis Plus的deleteById方法删除跑步目标
        return runningTargetMapper.deleteById(id) > 0;
    }
    
    @Override
    public RunningTarget getRunningTargetById(Long id) {
        // 使用MyBatis Plus的selectById方法根据ID获取跑步目标
        return runningTargetMapper.selectById(id);
    }
}
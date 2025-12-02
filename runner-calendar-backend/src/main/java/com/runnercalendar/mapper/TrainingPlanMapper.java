package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runnercalendar.entity.TrainingPlan;

/**
 * 训练计划Mapper接口
 * 继承MyBatis Plus的BaseMapper，提供基本的CRUD操作
 * @author RunnerCalendar
 */
public interface TrainingPlanMapper extends BaseMapper<TrainingPlan> {
    
    /**
     * 根据跑者ID查询训练计划
     * @param runnerId 跑者ID
     * @return 训练计划对象，如果不存在则返回null
     */
    TrainingPlan selectByRunnerId(Long runnerId);
}
package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runnercalendar.entity.TrainingPlan;
import java.util.List;

/**
 * 训练计划Mapper接口
 * 继承MyBatis Plus的BaseMapper，提供基本的CRUD操作
 * @author RunnerCalendar
 */
public interface TrainingPlanMapper extends BaseMapper<TrainingPlan> {
    
    /**
     * 根据跑者ID查询训练计划
     * @param runnerId 跑者ID
     * @return 训练计划对象列表，如果不存在则返回空列表
     */
    List<TrainingPlan> selectByRunnerId(Long runnerId);
}
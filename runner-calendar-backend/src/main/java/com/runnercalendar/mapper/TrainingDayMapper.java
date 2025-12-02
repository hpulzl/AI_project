package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runnercalendar.entity.TrainingDay;

import java.util.List;

/**
 * 训练日Mapper接口
 * 继承MyBatis Plus的BaseMapper，提供基本的CRUD操作
 * @author RunnerCalendar
 */
public interface TrainingDayMapper extends BaseMapper<TrainingDay> {
    /**
     * 根据训练计划ID查询训练日列表
     * @param planId 训练计划ID
     * @return 训练日列表
     */
    List<TrainingDay> selectByPlanId(Long planId);
}
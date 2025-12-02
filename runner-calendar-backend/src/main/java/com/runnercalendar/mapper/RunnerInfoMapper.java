package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runnercalendar.entity.RunnerInfo;

/**
 * 跑者信息Mapper接口
 * 继承MyBatis Plus的BaseMapper，提供基本的CRUD操作
 * @author RunnerCalendar
 */
public interface RunnerInfoMapper extends BaseMapper<RunnerInfo> {
    // 这里可以添加自定义的查询方法
}
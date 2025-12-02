package com.runnercalendar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import com.runnercalendar.entity.RunningRecord;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 跑步记录Mapper接口
 * 继承MyBatis Plus的BaseMapper，提供基本的CRUD操作
 * @author RunnerCalendar
 */
public interface RunningRecordMapper extends BaseMapper<RunningRecord> {
    /**
     * 根据跑者ID和日期范围查询跑步记录
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 跑步记录列表
     */
    List<RunningRecord> selectByRunnerIdAndDateRange(@Param("runnerId") Long runnerId, 
                                                    @Param("startDate") LocalDateTime startDate, 
                                                    @Param("endDate") LocalDateTime endDate);
    
    /**
     * 查询跑者在指定日期范围内的总距离
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 总距离（公里）
     */
    Double selectTotalDistanceByRunnerIdAndDateRange(@Param("runnerId") Long runnerId, 
                                                    @Param("startDate") LocalDateTime startDate, 
                                                    @Param("endDate") LocalDateTime endDate);
    
    /**
     * 查询跑者在指定日期范围内的总跑步次数
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 总跑步次数
     */
    Integer selectTotalRunsByRunnerIdAndDateRange(@Param("runnerId") Long runnerId, 
                                                 @Param("startDate") LocalDateTime startDate, 
                                                 @Param("endDate") LocalDateTime endDate);
    
    /**
     * 查询跑者在指定日期范围内的最长跑步距离
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 最长跑步距离（公里）
     */
    Double selectLongestRunByRunnerIdAndDateRange(@Param("runnerId") Long runnerId, 
                                                 @Param("startDate") LocalDateTime startDate, 
                                                 @Param("endDate") LocalDateTime endDate);
    
    /**
     * 查询跑者在指定日期范围内的总持续时间
     * @param runnerId 跑者ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 总持续时间（秒）
     */
    Integer selectTotalDurationByRunnerIdAndDateRange(@Param("runnerId") Long runnerId, 
                                                    @Param("startDate") LocalDateTime startDate, 
                                                    @Param("endDate") LocalDateTime endDate);
}
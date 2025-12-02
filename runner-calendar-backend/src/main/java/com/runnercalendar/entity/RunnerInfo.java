package com.runnercalendar.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 跑者信息实体类
 * 对应数据库表：runner_info
 * @author RunnerCalendar
 */
@Data
@TableName("runner_info")
public class RunnerInfo {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 年龄
     */
    private Integer age;
    
    /**
     * 跑龄（年）
     */
    private Integer runningAge;
    
    /**
     * 月跑量（公里）
     */
    private Double monthlyMileage;
    
    /**
     * 每周跑步次数
     */
    private Integer weeklyFrequency;
    
    /**
     * 近一年全马成绩（HH:MM:SS）
     */
    private String recentMarathonTime;
    
    /**
     * 全马PB目标（HH:MM:SS）
     */
    private String targetMarathonTime;
    
    /**
     * 目标完成时间
     */
    private String targetCompletionTime;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
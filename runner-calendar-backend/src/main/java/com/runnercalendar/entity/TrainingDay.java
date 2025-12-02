package com.runnercalendar.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 训练日实体类
 * 对应数据库表：training_day
 * @author RunnerCalendar
 */
@Data
@TableName("training_day")
public class TrainingDay {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 训练计划ID
     */
    private Long planId;
    
    /**
     * 训练日期
     */
    private LocalDate trainingDate;
    
    /**
     * 训练类型（E:轻松跑, M:马拉松配速跑, T:阈值跑, I:间歇跑, R:重复跑, REST:休息）
     */
    private String trainingType;
    
    /**
     * 距离（公里）
     */
    private Double distance;
    
    /**
     * 配速（MM:SS/KM）
     */
    private String pace;
    
    /**
     * 心率
     */
    private Integer heartRate;
    
    /**
     * 备注
     */
    private String notes;
    
    /**
     * 是否完成（0:未完成, 1:已完成）
     */
    private Boolean isCompleted;
    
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
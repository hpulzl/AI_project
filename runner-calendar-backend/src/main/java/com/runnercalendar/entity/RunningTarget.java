package com.runnercalendar.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 跑步目标实体类
 * 映射到running_target表
 * @author RunnerCalendar
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("running_target")
public class RunningTarget implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 跑者ID
     */
    private Long runnerId;
    
    /**
     * 年份
     */
    private Integer year;
    
    /**
     * 月份（1-12）
     */
    private Integer month;
    
    /**
     * 目标里程（公里）
     */
    private Double targetMileage;
    
    /**
     * 当前里程（公里）
     */
    private Double currentMileage;
    
    /**
     * 是否完成（0:未完成, 1:已完成）
     */
    private Boolean isCompleted;
    
    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;
    
    /**
     * 进度（计算字段，非数据库字段）
     */
    @TableField(exist = false)
    private Integer progress;
    
    /**
     * 计算进度
     */
    public Integer getProgress() {
        if (targetMileage == null || targetMileage <= 0) {
            return 0;
        }
        return Math.min((int) Math.round((currentMileage / targetMileage) * 100), 100);
    }
}

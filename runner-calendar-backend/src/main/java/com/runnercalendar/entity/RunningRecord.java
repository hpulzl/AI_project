package com.runnercalendar.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 跑步记录实体类
 * 对应数据库表：running_record
 * @author RunnerCalendar
 */
@Data
@TableName("running_record")
public class RunningRecord {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 跑者ID
     */
    private Long runnerId;
    
    /**
     * 跑步记录图片URL
     */
    private String imageUrl;
    
    /**
     * 备注
     */
    private String notes;
    
    /**
     * 记录日期
     */
    private LocalDateTime recordDate;
    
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
     * 持续时间（秒）
     */
    private Integer duration;
    
    /**
     * 训练类型（E:轻松跑, M:马拉松配速跑, T:阈值跑, I:间歇跑, R:重复跑）
     */
    private String trainingType;
    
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
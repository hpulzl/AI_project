-- 跑者日历数据库表设计

-- 创建数据库
CREATE DATABASE IF NOT EXISTS runner_calendar DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE runner_calendar;

-- 创建跑者信息表
CREATE TABLE `runner_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) NOT NULL COMMENT '姓名',
  `age` int NOT NULL COMMENT '年龄',
  `running_age` int NOT NULL COMMENT '跑龄（年）',
  `monthly_mileage` double NOT NULL COMMENT '月跑量（公里）',
  `weekly_frequency` int NOT NULL COMMENT '每周跑步次数',
  `recent_marathon_time` varchar(10) NOT NULL COMMENT '近一年全马成绩（HH:MM:SS）',
  `target_marathon_time` varchar(10) NOT NULL COMMENT '全马PB目标（HH:MM:SS）',
  `target_completion_time` varchar(20) NOT NULL COMMENT '目标完成时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跑者信息表';

-- 创建训练计划表
CREATE TABLE `training_plan` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `runner_id` bigint NOT NULL COMMENT '跑者ID',
  `plan_name` varchar(100) NOT NULL COMMENT '计划名称',
  `start_date` date NOT NULL COMMENT '开始日期',
  `end_date` date NOT NULL COMMENT '结束日期',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_runner_id` (`runner_id`),
  CONSTRAINT `fk_training_plan_runner` FOREIGN KEY (`runner_id`) REFERENCES `runner_info` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='训练计划表';

-- 创建训练日表
CREATE TABLE `training_day` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `plan_id` bigint NOT NULL COMMENT '训练计划ID',
  `training_date` date NOT NULL COMMENT '训练日期',
  `training_type` varchar(10) NOT NULL COMMENT '训练类型（E:轻松跑, M:马拉松配速跑, T:阈值跑, I:间歇跑, R:重复跑, REST:休息）',
  `distance` double NOT NULL COMMENT '距离（公里）',
  `pace` varchar(10) DEFAULT NULL COMMENT '配速（MM:SS/KM）',
  `heart_rate` int DEFAULT NULL COMMENT '心率',
  `notes` varchar(200) DEFAULT NULL COMMENT '备注',
  `is_completed` tinyint(1) DEFAULT '0' COMMENT '是否完成（0:未完成, 1:已完成）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_plan_id` (`plan_id`),
  KEY `idx_training_date` (`training_date`),
  CONSTRAINT `fk_training_day_plan` FOREIGN KEY (`plan_id`) REFERENCES `training_plan` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='训练日表';

-- 创建跑步记录表
CREATE TABLE `running_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `runner_id` bigint NOT NULL COMMENT '跑者ID',
  `image_url` varchar(200) DEFAULT NULL COMMENT '跑步记录图片URL',
  `notes` varchar(200) DEFAULT NULL COMMENT '备注',
  `record_date` datetime NOT NULL COMMENT '记录日期',
  `distance` double DEFAULT NULL COMMENT '距离（公里）',
  `pace` varchar(10) DEFAULT NULL COMMENT '配速（MM:SS/KM）',
  `heart_rate` int DEFAULT NULL COMMENT '心率',
  `duration` int DEFAULT NULL COMMENT '持续时间（秒）',
  `training_type` varchar(10) DEFAULT NULL COMMENT '训练类型（E:轻松跑, M:马拉松配速跑, T:阈值跑, I:间歇跑, R:重复跑）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_runner_id` (`runner_id`),
  KEY `idx_record_date` (`record_date`),
  KEY `idx_training_type` (`training_type`),
  CONSTRAINT `fk_running_record_runner` FOREIGN KEY (`runner_id`) REFERENCES `runner_info` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跑步记录表';
-- 创建跑步目标表
CREATE TABLE IF NOT EXISTS running_target (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    runner_id BIGINT NOT NULL COMMENT '跑者ID',
    year INT NOT NULL COMMENT '年份',
    month INT NOT NULL COMMENT '月份（1-12）',
    target_mileage DOUBLE NOT NULL COMMENT '目标里程（公里）',
    current_mileage DOUBLE NOT NULL DEFAULT 0 COMMENT '当前里程（公里）',
    is_completed TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否完成（0:未完成, 1:已完成）',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_runner_year_month (runner_id, year, month),
    KEY idx_year_month (year, month),
    CONSTRAINT fk_running_target_runner FOREIGN KEY (runner_id) REFERENCES runner_info (id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跑步目标表';

-- 插入测试数据
INSERT INTO running_target (runner_id, year, month, target_mileage, current_mileage, is_completed) VALUES
(1, 2025, 12, 50, 35.5, 0),
(1, 2025, 11, 45, 48.2, 1),
(2, 2025, 12, 60, 22.8, 0);

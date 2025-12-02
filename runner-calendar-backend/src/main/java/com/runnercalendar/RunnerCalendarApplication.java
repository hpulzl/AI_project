package com.runnercalendar;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 跑者日历后端应用启动类
 * Spring Boot应用的入口点
 * @author RunnerCalendar
 */
@SpringBootApplication
@MapperScan("com.runnercalendar.mapper") // 扫描Mapper接口所在的包
public class RunnerCalendarApplication {
    
    /**
     * 应用启动方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(RunnerCalendarApplication.class, args);
    }
}
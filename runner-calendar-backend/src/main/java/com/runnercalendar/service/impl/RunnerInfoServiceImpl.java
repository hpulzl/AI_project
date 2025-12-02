package com.runnercalendar.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.runnercalendar.entity.RunnerInfo;
import com.runnercalendar.mapper.RunnerInfoMapper;
import com.runnercalendar.service.RunnerInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 跑者信息服务实现类
 * 实现跑者信息相关的业务逻辑
 * @author RunnerCalendar
 */
@Service
public class RunnerInfoServiceImpl implements RunnerInfoService {
    
    @Autowired
    private RunnerInfoMapper runnerInfoMapper;
    
    @Override
    public RunnerInfo saveRunnerInfo(RunnerInfo runnerInfo) {
        // 如果跑者信息已存在，则更新；否则，插入
        if (runnerInfo.getId() != null) {
            runnerInfoMapper.updateById(runnerInfo);
        } else {
            runnerInfoMapper.insert(runnerInfo);
        }
        return runnerInfo;
    }
    
    @Override
    public RunnerInfo getRunnerInfoById(Long id) {
        // 根据ID查询跑者信息
        QueryWrapper<RunnerInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id);
        return runnerInfoMapper.selectOne(queryWrapper);
    }
    
    @Override
    public List<RunnerInfo> getAllRunnerInfo() {
        // 获取所有跑者信息
        return runnerInfoMapper.selectList(null);
    }
}
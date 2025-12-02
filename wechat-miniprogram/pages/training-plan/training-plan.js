// training-plan.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    trainingPlan: null,
    currentWeek: 1,
    totalWeeks: 0,
    weeklyTrainingDays: [],
    completedTasks: {}, // 存储已完成的训练任务ID
    weeklyCompletionRate: 0, // 本周完成率
    isLoading: false, // 加载状态指示器
    loadError: false, // 加载错误状态
    runnerInfo: null // 跑者信息
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 加载训练计划
    this.loadTrainingPlan();
  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    // 页面显示时重新加载数据
    this.loadTrainingPlan();
  },

  /**
   * 加载训练计划
   * @param {boolean} retry 是否是重试操作
   * @param {number} attemptCount 尝试次数，用于控制重试
   */
  loadTrainingPlan: function (retry = false, attemptCount = 0) {
    const app = getApp();
    let runnerInfo = app.globalData.runnerInfo;
    
    // 如果没有跑者ID，从本地存储获取
    if (!runnerInfo || !runnerInfo.id) {
      const localRunnerInfo = wx.getStorageSync('runnerInfo');
      if (localRunnerInfo && localRunnerInfo.id) {
        runnerInfo = localRunnerInfo;
        app.globalData.runnerInfo = runnerInfo;
        this.setData({
          runnerInfo: runnerInfo
        });
      } else {
        // 没有跑者信息，跳转到跑者信息页面
        wx.navigateTo({
          url: '/pages/runner-info/runner-info'
        });
        return;
      }
    }
    
    // 设置加载状态
    this.setData({
      isLoading: true,
      loadError: false,
      hasTrainingPlan: true // 默认假设存在训练计划
    });
    
    // 从API获取训练计划
    app.fetchTrainingPlan(runnerInfo.id,
      (data) => {
        // 检查是否是提示信息而不是训练计划
        if (data.code && data.code === 'NO_PLAN_FOUND') {
          // 显示没有训练计划的提示
          this.setData({
            hasTrainingPlan: false,
            noPlanMessage: data.message || '未找到训练计划',
            isLoading: false
          });
          return;
        }
        
        // 验证返回的数据结构
        if (!this.validateTrainingPlanData(data)) {
          this.handleInvalidData();
          return;
        }
        
        // 计算总周数
        const totalWeeks = this.calculateTotalWeeks(data);
        
        this.setData({
          trainingPlan: data,
          totalWeeks: totalWeeks,
          isLoading: false,
          hasTrainingPlan: true
        });
        
        // 加载已完成的训练任务
        this.loadCompletedTasks();
        
        // 获取本周训练安排
        this.getWeeklyTrainingDays();
      },
      (error) => {
        console.error('加载训练计划失败:', error);
        
        // 处理错误情况
        this.handleFetchError(retry, attemptCount, error);
      }
    );
  },
  
  /**
   * 验证训练计划数据结构的有效性
   * @param {Object} data 训练计划数据
   * @return {boolean} 数据是否有效
   */
  validateTrainingPlanData: function(data) {
    // 基本验证：确保返回的数据是对象，并且包含必要字段
    return data && 
           typeof data === 'object' && 
           Array.isArray(data.trainingDays) &&
           data.trainingDays.length > 0;
  },
  
  /**
   * 处理无效数据情况
   */
  handleInvalidData: function() {
    console.error('获取到的训练计划数据格式无效');
    this.setData({
      isLoading: false,
      loadError: true
    });
    
    // 尝试使用本地数据作为备选
    this.loadLocalTrainingPlan();
  },
  
  /**
   * 处理获取失败的情况
   * @param {boolean} retry 是否是重试操作
   * @param {number} attemptCount 当前尝试次数
   * @param {Error} error 错误对象
   */
  handleFetchError: function(retry, attemptCount, error) {
    // 最多重试3次
    if (!retry && attemptCount < 3) {
      // 指数退避重试策略
      const delay = Math.pow(2, attemptCount) * 1000;
      setTimeout(() => {
        console.log(`尝试重新获取训练计划 (${attemptCount + 1}/3)`);
        this.loadTrainingPlan(false, attemptCount + 1);
      }, delay);
    } else {
      // 显示错误状态
      this.setData({
        isLoading: false,
        loadError: true
      });
      
      // 如果是第一次加载失败或所有重试都失败，尝试使用本地数据
      this.loadLocalTrainingPlan();
      
      // 显示用户友好的错误提示
      this.showErrorNotification(error);
    }
  },
  
  /**
   * 显示错误通知
   * @param {Error} error 错误对象
   */
  showErrorNotification: function(error) {
    let errorMessage = '加载训练计划失败';
    
    // 根据不同的错误类型显示不同的错误信息
    if (error && error.errMsg && error.errMsg.indexOf('timeout') > -1) {
      errorMessage = '网络连接超时，请检查网络';
    } else if (error && error.errMsg && error.errMsg.indexOf('request:fail') > -1) {
      errorMessage = '网络请求失败，请稍后重试';
    }
    
    wx.showToast({
      title: errorMessage,
      icon: 'none',
      duration: 3000
    });
  },
  
  /**
   * 从本地加载训练计划（备用方案）
   */
  loadLocalTrainingPlan: function () {
    const app = getApp();
    const trainingPlan = app.globalData.trainingPlan;
    
    if (trainingPlan) {
      // 计算总周数
      const totalWeeks = this.calculateTotalWeeks(trainingPlan);
      
      this.setData({
        trainingPlan: trainingPlan,
        totalWeeks: totalWeeks
      });
      
      // 加载已完成的训练任务
      this.loadCompletedTasks();
      
      // 获取本周训练安排
      this.getWeeklyTrainingDays();
    }
  },
  
  /**
   * 重试加载训练计划
   */
  retryLoadTrainingPlan: function () {
    this.loadTrainingPlan(true);
  },

  /**
   * 计算训练计划总周数
   * @param {Object} trainingPlan 训练计划
   * @return {number} 总周数
   */
  calculateTotalWeeks: function (trainingPlan) {
    // 根据开始日期和结束日期计算总周数
    if (trainingPlan.startDate && trainingPlan.endDate) {
      const startDate = new Date(trainingPlan.startDate);
      const endDate = new Date(trainingPlan.endDate);
      
      // 计算两个日期之间的毫秒数
      const diffTime = Math.abs(endDate - startDate);
      // 转换为周数（向上取整）
      const diffWeeks = Math.ceil(diffTime / (1000 * 60 * 60 * 24 * 7));
      
      return diffWeeks;
    } else if (trainingPlan.trainingDays && trainingPlan.trainingDays.length > 0) {
      // 兼容处理：如果没有开始和结束日期，根据训练日数量计算
      return Math.ceil(trainingPlan.trainingDays.length / 7);
    }
    return 0;
  },

  /**
   * 加载已完成的训练任务
   */
  loadCompletedTasks: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo || this.data.runnerInfo;
    
    if (!runnerInfo || !runnerInfo.id) {
      // 从本地存储加载已完成的训练任务
      const completedTasks = wx.getStorageSync('completedTasks') || {};
      this.setData({
        completedTasks: completedTasks
      });
      return;
    }
    
    // 从API获取已完成的训练任务
    app.request({
      url: '/training-plan/completed-tasks/' + runnerInfo.id,
      method: 'GET',
      showLoading: false,
      success: (data) => {
        // 保存到本地存储
        wx.setStorageSync('completedTasks', data);
        this.setData({
          completedTasks: data
        });
      },
      fail: (error) => {
        console.error('加载已完成任务失败:', error);
        // 从本地存储加载已完成的训练任务
        const completedTasks = wx.getStorageSync('completedTasks') || {};
        this.setData({
          completedTasks: completedTasks
        });
      }
    });
  },

  /**
   * 保存已完成的训练任务
   */
  saveCompletedTasks: function () {
    wx.setStorageSync('completedTasks', this.data.completedTasks);
  },

  /**
   * 获取本周训练安排
   */
  getWeeklyTrainingDays: function () {
    const trainingPlan = this.data.trainingPlan;
    let weeklyTrainingDays = [];
    
    if (trainingPlan && trainingPlan.trainingDays) {
      const currentWeek = this.data.currentWeek;
      const startIndex = (currentWeek - 1) * 7;
      const endIndex = startIndex + 7;
      
      // 获取本周的训练日
      weeklyTrainingDays = trainingPlan.trainingDays.slice(startIndex, endIndex);
    }
    
    // 处理训练日数据，添加星期几和完成状态
    const processedDays = weeklyTrainingDays.map(day => {
      // 添加星期几
      const date = new Date(day.trainingDate);
      const dayOfWeek = this.getDayOfWeek(date.getDay());
      
      // 添加完成状态
      const isCompleted = this.data.completedTasks[day.id] || false;
      
      return {
        ...day,
        dayOfWeek: dayOfWeek,
        isCompleted: isCompleted
      };
    });
    
    this.setData({
      weeklyTrainingDays: processedDays
    });
    
    // 计算本周完成率
    this.calculateWeeklyCompletionRate();
  },

  /**
   * 获取星期几
   * @param {number} day 星期几（0-6，0表示周日）
   * @return {string} 星期几中文
   */
  getDayOfWeek: function (day) {
    const days = ['周日', '周一', '周二', '周三', '周四', '周五', '周六'];
    return days[day];
  },

  /**
   * 计算本周完成率
   */
  calculateWeeklyCompletionRate: function () {
    const weeklyTrainingDays = this.data.weeklyTrainingDays;
    if (weeklyTrainingDays.length === 0) {
      this.setData({
        weeklyCompletionRate: 0
      });
      return;
    }
    
    // 过滤掉休息的训练日
    const actualTrainingDays = weeklyTrainingDays.filter(day => day.trainingType !== 'REST');
    if (actualTrainingDays.length === 0) {
      this.setData({
        weeklyCompletionRate: 0
      });
      return;
    }
    
    // 计算已完成的训练日数量
    const completedCount = actualTrainingDays.filter(day => day.isCompleted).length;
    
    // 计算完成率
    const completionRate = Math.round((completedCount / actualTrainingDays.length) * 100);
    
    this.setData({
      weeklyCompletionRate: completionRate
    });
  },

  /**
   * 上一周
   */
  prevWeek: function () {
    if (this.data.currentWeek > 1) {
      this.setData({
        currentWeek: this.data.currentWeek - 1
      });
      this.getWeeklyTrainingDays();
    }
  },

  /**
   * 下一周
   */
  nextWeek: function () {
    if (this.data.currentWeek < this.data.totalWeeks) {
      this.setData({
        currentWeek: this.data.currentWeek + 1
      });
      this.getWeeklyTrainingDays();
    }
  },

  /**
   * 切换训练任务完成状态
   * @param {Object} e 事件对象
   */
  toggleComplete: function (e) {
    const id = e.currentTarget.dataset.id;
    const completedTasks = this.data.completedTasks;
    const newStatus = !completedTasks[id];
    
    // 立即更新UI状态，提供即时反馈
    completedTasks[id] = newStatus;
    this.setData({
      completedTasks: completedTasks
    });
    
    // 更新本周训练安排
    this.getWeeklyTrainingDays();
    
    // 保存到本地作为备用
    this.saveCompletedTasks();
    
    // 同步到后端API
    this.syncTaskStatusToBackend(id, newStatus);
  },
  
  /**
   * 同步任务状态到后端
   * @param {string} taskId 任务ID
   * @param {boolean} completed 是否完成
   */
  syncTaskStatusToBackend: function(taskId, completed) {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    
    if (!runnerInfo || !runnerInfo.id) {
      console.log('无跑者信息，跳过后端同步');
      return;
    }
    
    app.request({
      url: '/training-plan/task/status',
      method: 'POST',
      data: {
        runnerId: runnerInfo.id,
        taskId: taskId,
        completed: completed,
        completedAt: completed ? new Date().toISOString() : null
      },
      showLoading: false, // 不显示加载提示，避免影响用户体验
      success: (res) => {
        console.log('训练任务状态同步成功:', taskId);
      },
      fail: (error) => {
        console.error('训练任务状态同步失败:', error);
        
        // 同步失败时，可以稍后重试或保持本地状态
        // 这里我们选择保持本地状态，因为用户已经看到了更新的UI
        
        // 可以记录失败的同步任务，以便后续重新尝试
        this.queueSyncTask(taskId, completed);
      }
    });
  },
  
  /**
   * 队列失败的同步任务，以便后续重试
   * @param {string} taskId 任务ID
   * @param {boolean} completed 是否完成
   */
  queueSyncTask: function(taskId, completed) {
    let syncQueue = wx.getStorageSync('failedSyncTasks') || [];
    
    // 添加到队列
    syncQueue.push({
      taskId: taskId,
      completed: completed,
      timestamp: new Date().getTime()
    });
    
    // 保存队列
    wx.setStorageSync('failedSyncTasks', syncQueue);
  },

  /**
   * 获取训练类型的CSS类名
   * @param {string} type 训练类型
   * @return {string} CSS类名
   */
  getTrainingTypeClass: function (type) {
    switch (type) {
      case 'E':
        return 'tag-easy';
      case 'M':
        return 'tag-marathon';
      case 'T':
        return 'tag-threshold';
      case 'I':
        return 'tag-interval';
      case 'R':
        return 'tag-repetition';
      case 'REST':
        return 'tag-rest';
      default:
        return '';
    }
  },

  /**
   * 获取训练类型的中文名称
   * @param {string} type 训练类型
   * @return {string} 中文名称
   */
  getTrainingTypeText: function (type) {
    switch (type) {
      case 'E':
        return '轻松跑';
      case 'M':
        return '马拉松配速跑';
      case 'T':
        return '阈值跑';
      case 'I':
        return '间歇跑';
      case 'R':
        return '重复跑';
      case 'REST':
        return '休息';
      default:
        return type;
    }
  },

  /**
   * 跳转到跑者信息页面
   */
  goToRunnerInfo: function () {
    wx.navigateTo({
      url: '/pages/runner-info/runner-info'
    });
  },
  
  /**
   * 跳转到打卡详情页
   * @param {Object} e 事件对象
   */
  goToRunningRecord: function (e) {
    const id = e.currentTarget.dataset.id;
    const trainingDate = e.currentTarget.dataset.date;
    
    wx.navigateTo({
      url: '/pages/running-record/running-record?trainingId=' + id + '&date=' + trainingDate
    });
  }
});
// runner-info.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    runnerInfo: {
      name: '',
      age: '',
      runningAge: '',
      monthlyMileage: '',
      weeklyFrequency: '',
      recentMarathonTime: '',
      targetMarathonTime: '',
      targetCompletionTime: ''
    },
    targetCompletionTimeOptions: ['3个月', '6个月', '一年内'],
    targetCompletionTimeIndex: 0,
    // 时间选择器选项
    hourOptions: [],
    minuteOptions: [],
    secondOptions: [],
    // 近一年全马成绩时间值
    recentMarathonHour: 0,
    recentMarathonMinute: 0,
    recentMarathonSecond: 0,
    // 全马PB目标时间值
    targetMarathonHour: 0,
    targetMarathonMinute: 0,
    targetMarathonSecond: 0
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 初始化时间选择器选项
    this.initTimePickerOptions();
    // 从全局数据加载跑者信息
    this.loadRunnerInfo();
  },
  
  /**
   * 初始化时间选择器选项
   */
  initTimePickerOptions: function() {
    // 生成小时选项（0-9小时）
    const hourOptions = [];
    for (let i = 0; i <= 9; i++) {
      hourOptions.push(i.toString().padStart(2, '0'));
    }
    
    // 生成分钟和秒选项（0-59）
    const minuteOptions = [];
    const secondOptions = [];
    for (let i = 0; i < 60; i++) {
      minuteOptions.push(i.toString().padStart(2, '0'));
      secondOptions.push(i.toString().padStart(2, '0'));
    }
    
    this.setData({
      hourOptions: hourOptions,
      minuteOptions: minuteOptions,
      secondOptions: secondOptions
    });
  },

  /**
   * 从全局数据加载跑者信息
   */
  loadRunnerInfo: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    if (runnerInfo) {
      // 设置跑者信息
      this.setData({
        runnerInfo: runnerInfo
      });
      
      // 设置目标完成时间索引
      const index = this.data.targetCompletionTimeOptions.indexOf(runnerInfo.targetCompletionTime);
      if (index !== -1) {
        this.setData({
          targetCompletionTimeIndex: index
        });
      }
      
      // 解析近一年全马成绩时间
      if (runnerInfo.recentMarathonTime) {
        const timeParts = runnerInfo.recentMarathonTime.split(':');
        if (timeParts.length === 3) {
          // 确保时间值在合理范围内
          const hour = Math.min(Math.max(parseInt(timeParts[0]) || 0, 0), 9);
          const minute = Math.min(Math.max(parseInt(timeParts[1]) || 0, 0), 59);
          const second = Math.min(Math.max(parseInt(timeParts[2]) || 0, 0), 59);
          
          this.setData({
            recentMarathonHour: hour,
            recentMarathonMinute: minute,
            recentMarathonSecond: second
          });
        }
      }
      
      // 解析全马PB目标时间
      if (runnerInfo.targetMarathonTime) {
        const timeParts = runnerInfo.targetMarathonTime.split(':');
        if (timeParts.length === 3) {
          // 确保时间值在合理范围内
          const hour = Math.min(Math.max(parseInt(timeParts[0]) || 0, 0), 9);
          const minute = Math.min(Math.max(parseInt(timeParts[1]) || 0, 0), 59);
          const second = Math.min(Math.max(parseInt(timeParts[2]) || 0, 0), 59);
          
          this.setData({
            targetMarathonHour: hour,
            targetMarathonMinute: minute,
            targetMarathonSecond: second
          });
        }
      }
    }
  },

  /**
   * 姓名输入事件处理
   * @param {Object} e 事件对象
   */
  onNameInput: function (e) {
    this.setData({
      'runnerInfo.name': e.detail.value
    });
  },

  /**
   * 年龄输入事件处理
   * @param {Object} e 事件对象
   */
  onAgeInput: function (e) {
    this.setData({
      'runnerInfo.age': parseInt(e.detail.value) || ''
    });
  },

  /**
   * 跑龄输入事件处理
   * @param {Object} e 事件对象
   */
  onRunningAgeInput: function (e) {
    this.setData({
      'runnerInfo.runningAge': parseInt(e.detail.value) || ''
    });
  },

  /**
   * 月跑量输入事件处理
   * @param {Object} e 事件对象
   */
  onMonthlyMileageInput: function (e) {
    this.setData({
      'runnerInfo.monthlyMileage': parseFloat(e.detail.value) || ''
    });
  },

  /**
   * 每周跑步次数输入事件处理
   * @param {Object} e 事件对象
   */
  onWeeklyFrequencyInput: function (e) {
    this.setData({
      'runnerInfo.weeklyFrequency': parseInt(e.detail.value) || ''
    });
  },

  /**
   * 近一年全马成绩小时选择事件处理
   * @param {Object} e 事件对象
   */
  onRecentMarathonHourChange: function (e) {
    const hour = parseInt(e.detail.value);
    this.setData({
      recentMarathonHour: hour
    });
    this.updateRecentMarathonTime();
  },

  /**
   * 近一年全马成绩分钟选择事件处理
   * @param {Object} e 事件对象
   */
  onRecentMarathonMinuteChange: function (e) {
    const minute = parseInt(e.detail.value);
    this.setData({
      recentMarathonMinute: minute
    });
    this.updateRecentMarathonTime();
  },

  /**
   * 近一年全马成绩秒选择事件处理
   * @param {Object} e 事件对象
   */
  onRecentMarathonSecondChange: function (e) {
    const second = parseInt(e.detail.value);
    this.setData({
      recentMarathonSecond: second
    });
    this.updateRecentMarathonTime();
  },

  /**
   * 全马PB目标小时选择事件处理
   * @param {Object} e 事件对象
   */
  onTargetMarathonHourChange: function (e) {
    const hour = parseInt(e.detail.value);
    this.setData({
      targetMarathonHour: hour
    });
    this.updateTargetMarathonTime();
  },

  /**
   * 全马PB目标分钟选择事件处理
   * @param {Object} e 事件对象
   */
  onTargetMarathonMinuteChange: function (e) {
    const minute = parseInt(e.detail.value);
    this.setData({
      targetMarathonMinute: minute
    });
    this.updateTargetMarathonTime();
  },

  /**
   * 全马PB目标秒选择事件处理
   * @param {Object} e 事件对象
   */
  onTargetMarathonSecondChange: function (e) {
    const second = parseInt(e.detail.value);
    this.setData({
      targetMarathonSecond: second
    });
    this.updateTargetMarathonTime();
  },

  /**
   * 更新近一年全马成绩时间格式
   */
  updateRecentMarathonTime: function() {
    const hour = this.data.recentMarathonHour.toString().padStart(2, '0');
    const minute = this.data.recentMarathonMinute.toString().padStart(2, '0');
    const second = this.data.recentMarathonSecond.toString().padStart(2, '0');
    
    this.setData({
      'runnerInfo.recentMarathonTime': `${hour}:${minute}:${second}`
    });
  },

  /**
   * 更新全马PB目标时间格式
   */
  updateTargetMarathonTime: function() {
    const hour = this.data.targetMarathonHour.toString().padStart(2, '0');
    const minute = this.data.targetMarathonMinute.toString().padStart(2, '0');
    const second = this.data.targetMarathonSecond.toString().padStart(2, '0');
    
    this.setData({
      'runnerInfo.targetMarathonTime': `${hour}:${minute}:${second}`
    });
  },

  /**
   * 目标完成时间选择事件处理
   * @param {Object} e 事件对象
   */
  onTargetCompletionTimeChange: function (e) {
    const index = e.detail.value;
    this.setData({
      targetCompletionTimeIndex: index,
      'runnerInfo.targetCompletionTime': this.data.targetCompletionTimeOptions[index]
    });
  },

  /**
   * 保存跑者信息并生成训练计划
   */
  saveRunnerInfo: function () {
    const runnerInfo = this.data.runnerInfo;
    
    // 表单验证
    if (!this.validateForm(runnerInfo)) {
      return;
    }
    
    // 显示加载提示
    wx.showLoading({
      title: '生成训练计划中...',
      mask: true
    });
    
    const app = getApp();
    
    // 先保存跑者信息到后端
    app.request({
      url: '/runner',
      method: 'POST',
      data: runnerInfo,
      success: (res) => {
        // 保存成功，更新全局跑者信息
        app.saveRunnerInfo(res);
        
        // 调用API生成训练计划
        this.generateTrainingPlan(res.id);
      },
      fail: (error) => {
        wx.hideLoading();
        wx.showToast({
          title: '保存失败，请重试',
          icon: 'none'
        });
        console.error('保存跑者信息失败:', error);
      }
    });
  },

  /**
   * 验证时间格式是否正确
   * @param {string} time 时间字符串，支持H:M:S、HH:MM:SS等格式
   * @return {boolean} 验证结果
   */
  validateTimeFormat: function(time) {
    // 检查是否符合时间格式，支持H:M:S、HH:MM:SS等
    const timeRegex = /^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})$/;
    if (!timeRegex.test(time)) {
      return false;
    }
    
    // 解析时间组件
    const [, hours, minutes, seconds] = time.match(timeRegex);
    const h = parseInt(hours);
    const m = parseInt(minutes);
    const s = parseInt(seconds);
    
    // 验证各部分数值是否在合理范围内
    return h >= 0 && h <= 9 && m >= 0 && m <= 59 && s >= 0 && s <= 59;
  },
  
  /**
   * 验证PB目标是否合理（应该小于当前成绩）
   * @param {string} currentTime 当前成绩时间
   * @param {string} targetTime 目标成绩时间
   * @return {boolean} 验证结果
   */
  validateTargetReasonable: function(currentTime, targetTime) {
    // 将时间字符串转换为总秒数进行比较
    const currentSeconds = this.timeToSeconds(currentTime);
    const targetSeconds = this.timeToSeconds(targetTime);
    
    // 目标时间应该小于当前时间（更快的成绩）
    return targetSeconds < currentSeconds;
  },
  
  /**
   * 将HH:MM:SS格式的时间转换为总秒数
   * @param {string} time 时间字符串
   * @return {number} 总秒数
   */
  timeToSeconds: function(time) {
    const [hours, minutes, seconds] = time.split(':').map(Number);
    return hours * 3600 + minutes * 60 + seconds;
  },
  
  /**
   * 表单验证
   * @param {Object} runnerInfo 跑者信息
   * @return {boolean} 验证结果
   */
  validateForm: function (runnerInfo) {
    if (!runnerInfo.name) {
      wx.showToast({
        title: '请输入姓名',
        icon: 'none'
      });
      return false;
    }
    
    if (!runnerInfo.age || runnerInfo.age < 18) {
      wx.showToast({
        title: '请输入有效的年龄（至少18岁）',
        icon: 'none'
      });
      return false;
    }
    
    if (!runnerInfo.runningAge || runnerInfo.runningAge < 0) {
      wx.showToast({
        title: '请输入有效的跑龄',
        icon: 'none'
      });
      return false;
    }
    
    if (!runnerInfo.monthlyMileage || runnerInfo.monthlyMileage < 0) {
      wx.showToast({
        title: '请输入有效的月跑量',
        icon: 'none'
      });
      return false;
    }
    
    if (!runnerInfo.weeklyFrequency || runnerInfo.weeklyFrequency < 1 || runnerInfo.weeklyFrequency > 7) {
      wx.showToast({
        title: '请输入有效的每周跑步次数（1-7次）',
        icon: 'none'
      });
      return false;
    }
    
    // 验证近一年全马成绩时间格式
    if (!runnerInfo.recentMarathonTime) {
      wx.showToast({
        title: '请选择近一年全马成绩',
        icon: 'none'
      });
      return false;
    }
    
    if (!this.validateTimeFormat(runnerInfo.recentMarathonTime)) {
      wx.showToast({
        title: '近一年全马成绩格式不正确',
        icon: 'none'
      });
      return false;
    }
    
    // 验证全马PB目标时间格式
    if (!runnerInfo.targetMarathonTime) {
      wx.showToast({
        title: '请选择全马PB目标',
        icon: 'none'
      });
      return false;
    }
    
    if (!this.validateTimeFormat(runnerInfo.targetMarathonTime)) {
      wx.showToast({
        title: '全马PB目标格式不正确',
        icon: 'none'
      });
      return false;
    }
    
    // 验证PB目标是否小于现有成绩（更合理的目标）
    if (!this.validateTargetReasonable(runnerInfo.recentMarathonTime, runnerInfo.targetMarathonTime)) {
      wx.showToast({
        title: 'PB目标应该小于当前成绩',
        icon: 'none'
      });
      return false;
    }
    
    return true;
  },

  /**
   * 调用API生成训练计划
   * @param {number} runnerId 跑者ID
   */
  generateTrainingPlan: function (runnerId) {
    const app = getApp();
    
    app.request({
      url: '/training-plan',
      method: 'POST',
      data: {
        runnerId: runnerId
      },
      success: (res) => {
        wx.hideLoading();
        
        // 检查训练计划是否生成成功
        if (res && res.planName && res.trainingDays) {
          // 保存训练计划到全局数据
          app.saveTrainingPlan(res);
          
          wx.showToast({
            title: '训练计划生成成功',
            icon: 'success'
          });
          
          // 跳转到训练计划页面
          setTimeout(() => {
            wx.navigateTo({
              url: '/pages/training-plan/training-plan'
            });
          }, 1500);
        } else {
          wx.showToast({
            title: '生成训练计划失败，数据格式错误',
            icon: 'none'
          });
          console.error('生成训练计划失败，数据格式错误:', res);
        }
      },
      fail: (error) => {
        wx.hideLoading();
        wx.showToast({
          title: '生成训练计划失败，请重试',
          icon: 'none'
        });
        console.error('生成训练计划失败:', error);
      }
    });
  }
});
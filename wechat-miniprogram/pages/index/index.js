// index.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    runnerName: '跑者',
    currentDate: '',
    todayTraining: null,
    stats: {
      totalDistance: '0',
      totalRuns: '0',
      averagePace: '--:--',
      longestRun: '0'
    },
    completedTrainings: 0,
    totalTrainings: 0,
    progressPercentage: 0
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 获取当前日期
    this.setCurrentDate();
    
    // 获取跑者信息
    this.getRunnerInfo();
    
    // 获取今日训练
    this.getTodayTraining();
    
    // 获取跑步统计
    this.getRunningStats();
    
    // 计算训练进度
    this.calculateTrainingProgress();
  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    // 页面显示时更新数据
    this.getRunnerInfo();
    this.getTodayTraining();
    this.getRunningStats();
    this.calculateTrainingProgress();
  },

  /**
   * 设置当前日期
   */
  setCurrentDate: function () {
    const date = new Date();
    const year = date.getFullYear();
    const month = date.getMonth() + 1;
    const day = date.getDate();
    const currentDate = `${year}年${month}月${day}日`;
    this.setData({
      currentDate: currentDate
    });
  },

  /**
   * 获取跑者信息
   */
  getRunnerInfo: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    if (runnerInfo) {
      this.setData({
        runnerName: runnerInfo.name
      });
    }
  },

  /**
   * 获取今日训练
   */
  getTodayTraining: function () {
    const app = getApp();
    const trainingPlan = app.globalData.trainingPlan;
    
    if (trainingPlan && trainingPlan.trainingDays) {
      const today = new Date().toISOString().split('T')[0];
      const todayTraining = trainingPlan.trainingDays.find(day => {
        return day.trainingDate === today;
      });
      
      this.setData({
        todayTraining: todayTraining
      });
    }
  },

  /**
   * 获取跑步统计
   */
  getRunningStats: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    
    if (runnerInfo && runnerInfo.id) {
      // 调用API获取真实的跑步统计数据
      app.request({
        url: `/running-record/runner/${runnerInfo.id}/stats`,
        method: 'GET',
        success: (res) => {
          if (res) {
            this.setData({
              stats: res
            });
          }
        },
        fail: (error) => {
          console.error('获取跑步统计失败:', error);
          // 失败时使用默认数据
          this.setData({
            stats: {
              totalDistance: '0',
              totalRuns: '0',
              averagePace: '--:--',
              longestRun: '0'
            }
          });
        }
      });
    } else {
      // 没有跑者信息时使用默认数据
      this.setData({
        stats: {
          totalDistance: '0',
          totalRuns: '0',
          averagePace: '--:--',
          longestRun: '0'
        }
      });
    }
  },

  /**
   * 计算训练进度
   */
  calculateTrainingProgress: function () {
    const app = getApp();
    const trainingPlan = app.globalData.trainingPlan;
    
    if (trainingPlan && trainingPlan.trainingDays) {
      const totalTrainings = trainingPlan.trainingDays.length;
      
      // 从本地存储获取已完成的训练任务
      const completedTasks = wx.getStorageSync('completedTasks') || {};
      
      // 计算已完成的训练次数
      let completedTrainings = 0;
      trainingPlan.trainingDays.forEach(day => {
        if (completedTasks[day.id]) {
          completedTrainings++;
        }
      });
      
      // 计算进度百分比
      const progressPercentage = totalTrainings > 0 ? Math.round((completedTrainings / totalTrainings) * 100) : 0;
      
      this.setData({
        completedTrainings: completedTrainings,
        totalTrainings: totalTrainings,
        progressPercentage: progressPercentage
      });
    }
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
   * 跳转到跑步打卡页面
   */
  goToRunningRecord: function () {
    wx.switchTab({
      url: '/pages/running-record/running-record'
    });
  }
});
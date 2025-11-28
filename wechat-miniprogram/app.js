// app.js
App({
  /**
   * 当小程序初始化完成时，会触发 onLaunch（全局只触发一次）
   */
  onLaunch: function () {
    // 环境配置
    const envConfig = {
      development: {
        baseUrl: 'http://localhost:8080/api' // 开发环境API地址
      },
      production: {
        baseUrl: 'https://api.runnercalendar.com/api' // 生产环境API地址
      }
    };
    
    // 当前环境，可根据实际情况切换
    const currentEnv = 'development';
    
    // 初始化全局数据
    this.globalData = {
      runnerInfo: null,
      trainingPlan: null,
      baseUrl: envConfig[currentEnv].baseUrl // 后端API基础地址
    };
    
    // 从本地存储加载跑者信息
    this.loadRunnerInfo();
    
    // 从本地存储加载训练计划
    this.loadTrainingPlan();
  },

  /**
   * 从本地存储加载跑者信息
   */
  loadRunnerInfo: function() {
    const runnerInfo = wx.getStorageSync('runnerInfo');
    if (runnerInfo) {
      this.globalData.runnerInfo = runnerInfo;
    }
  },

  /**
   * 保存跑者信息到本地存储
   * @param {Object} runnerInfo 跑者信息
   */
  saveRunnerInfo: function(runnerInfo) {
    this.globalData.runnerInfo = runnerInfo;
    wx.setStorageSync('runnerInfo', runnerInfo);
  },

  /**
   * 从本地存储加载训练计划
   */
  loadTrainingPlan: function() {
    const trainingPlan = wx.getStorageSync('trainingPlan');
    if (trainingPlan) {
      this.globalData.trainingPlan = trainingPlan;
    }
  },

  /**
   * 保存训练计划到本地存储
   * @param {Object} trainingPlan 训练计划
   */
  saveTrainingPlan: function(trainingPlan) {
    this.globalData.trainingPlan = trainingPlan;
    wx.setStorageSync('trainingPlan', trainingPlan);
  },

  /**
   * 封装的网络请求函数
   * @param {Object} options 请求选项
   */
  request: function(options) {
    const that = this;
    wx.request({
      url: that.globalData.baseUrl + options.url,
      method: options.method || 'GET',
      data: options.data || {},
      header: {
        'content-type': 'application/json'
      },
      success: function(res) {
        if (options.success) {
          options.success(res.data);
        }
      },
      fail: function(error) {
        wx.showToast({
          title: '网络请求失败',
          icon: 'none'
        });
        if (options.fail) {
          options.fail(error);
        }
      },
      complete: function() {
        if (options.complete) {
          options.complete();
        }
      }
    });
  }
});
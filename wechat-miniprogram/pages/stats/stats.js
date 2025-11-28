// stats.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    // 日期范围
    dateRange: [],
    dateRangeText: '最近30天',
    startDate: '',
    endDate: '',
    
    // 统计数据
    stats: {
      totalDistance: '0',
      totalRuns: '0',
      averagePace: '--:--',
      averageHeartRate: '0',
      longestRun: '0',
      totalDuration: '0'
    },
    
    // 训练类型分布
    trainingTypeDistribution: [],
    
    // 跑步记录列表
    runningRecords: [],
    
    // 训练类型映射
    trainingTypeMap: {
      'E': '轻松跑',
      'M': '马拉松配速跑',
      'T': '阈值跑',
      'I': '间歇跑',
      'R': '重复跑'
    }
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 初始化日期范围
    this.initDateRange();
    
    // 加载统计数据
    this.loadStats();
  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    // 页面显示时重新加载数据
    this.loadStats();
  },

  /**
   * 初始化日期范围
   */
  initDateRange: function () {
    const today = new Date();
    const endDate = today.toISOString().split('T')[0];
    
    // 设置默认统计周期为最近30天
    const startDate = new Date(today.getTime() - 30 * 24 * 60 * 60 * 1000).toISOString().split('T')[0];
    
    this.setData({
      startDate: startDate,
      endDate: endDate,
      dateRange: [startDate, endDate],
      dateRangeText: `${startDate} 至 ${endDate}`
    });
  },

  /**
   * 日期范围选择事件处理
   * @param {Object} e 事件对象
   */
  onDateRangeChange: function (e) {
    const dateRange = e.detail.value;
    const startDate = dateRange[0];
    const endDate = dateRange[1];
    
    this.setData({
      dateRange: dateRange,
      startDate: startDate,
      endDate: endDate,
      dateRangeText: `${startDate} 至 ${endDate}`
    });
    
    // 重新加载统计数据
    this.loadStats();
  },

  /**
   * 加载统计数据
   */
  loadStats: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    
    if (!runnerInfo || !runnerInfo.id) {
      wx.showToast({
        title: '请先完善跑者信息',
        icon: 'none'
      });
      return;
    }
    
    // 显示加载提示
    wx.showLoading({
      title: '加载中...',
      mask: true
    });
    
    // 调用API获取统计数据
    app.request({
      url: `/running-record/runner/${runnerInfo.id}/stats/range?startDate=${this.data.startDate}&endDate=${this.data.endDate}`,
      method: 'GET',
      success: (res) => {
        if (res) {
          this.setData({
            stats: res
          });
          
          // 加载跑步记录
          this.loadRunningRecords();
        } else {
          wx.hideLoading();
          wx.showToast({
            title: '加载失败，数据格式错误',
            icon: 'none'
          });
          console.error('加载统计数据失败，数据格式错误:', res);
        }
      },
      fail: (error) => {
        wx.hideLoading();
        wx.showToast({
          title: '加载失败，请重试',
          icon: 'none'
        });
        console.error('加载统计数据失败:', error);
      }
    });
  },

  /**
   * 加载跑步记录
   */
  loadRunningRecords: function () {
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    
    app.request({
      url: `/running-record/runner/${runnerInfo.id}/range?startDate=${this.data.startDate}&endDate=${this.data.endDate}`,
      method: 'GET',
      success: (res) => {
        // 处理跑步记录
        const processedRecords = res.map(record => {
          return {
            ...record,
            recordDate: this.formatDate(record.recordDate)
          };
        });
        
        this.setData({
          runningRecords: processedRecords
        });
        
        // 计算训练类型分布
        this.calculateTrainingTypeDistribution(processedRecords);
        
        wx.hideLoading();
      },
      fail: (error) => {
        wx.hideLoading();
        wx.showToast({
          title: '加载记录失败，请重试',
          icon: 'none'
        });
        console.error('加载跑步记录失败:', error);
      }
    });
  },

  /**
   * 计算训练类型分布
   * @param {Array} records 跑步记录列表
   */
  calculateTrainingTypeDistribution: function (records) {
    // 统计各训练类型的次数
    const typeCount = {};
    let totalCount = 0;
    
    records.forEach(record => {
      const type = record.trainingType;
      typeCount[type] = (typeCount[type] || 0) + 1;
      totalCount++;
    });
    
    // 转换为分布数据
    const distribution = [];
    for (const [type, count] of Object.entries(typeCount)) {
      const percentage = totalCount > 0 ? Math.round((count / totalCount) * 100) : 0;
      distribution.push({
        type: this.data.trainingTypeMap[type] || type,
        count: count,
        percentage: percentage
      });
    }
    
    // 按次数降序排序
    distribution.sort((a, b) => b.count - a.count);
    
    this.setData({
      trainingTypeDistribution: distribution
    });
  },

  /**
   * 格式化日期
   * @param {string} dateString 日期字符串
   * @return {string} 格式化后的日期
   */
  formatDate: function (dateString) {
    if (!dateString) return '';
    
    // 假设日期字符串格式为 ISO 格式，如：2023-10-01T12:00:00
    const date = new Date(dateString);
    const year = date.getFullYear();
    const month = date.getMonth() + 1;
    const day = date.getDate();
    
    return `${year}-${month.toString().padStart(2, '0')}-${day.toString().padStart(2, '0')}`;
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
    return this.data.trainingTypeMap[type] || type;
  }
});
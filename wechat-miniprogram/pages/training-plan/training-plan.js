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
    weeklyCompletionRate: 0 // 本周完成率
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
   */
  loadTrainingPlan: function () {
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
    const completedTasks = wx.getStorageSync('completedTasks') || {};
    this.setData({
      completedTasks: completedTasks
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
    
    // 切换完成状态
    completedTasks[id] = !completedTasks[id];
    
    this.setData({
      completedTasks: completedTasks
    });
    
    // 保存已完成的训练任务
    this.saveCompletedTasks();
    
    // 更新本周训练安排
    this.getWeeklyTrainingDays();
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
  }
});
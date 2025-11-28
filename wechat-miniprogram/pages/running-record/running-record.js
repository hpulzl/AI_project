// running-record.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    runningRecord: {
      distance: '',
      time: '',
      pace: '',
      heartRate: '',
      trainingType: '',
      notes: ''
    },
    trainingTypeOptions: ['轻松跑', '马拉松配速跑', '阈值跑', '间歇跑', '重复跑'],
    trainingTypeIndex: 0,
    trainingTypeMap: {
      '轻松跑': 'E',
      '马拉松配速跑': 'M',
      '阈值跑': 'T',
      '间歇跑': 'I',
      '重复跑': 'R'
    }
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 初始化训练类型
    this.setData({
      'runningRecord.trainingType': this.data.trainingTypeMap[this.data.trainingTypeOptions[0]]
    });
  },

  /**
   * 距离输入事件处理
   * @param {Object} e 事件对象
   */
  onDistanceInput: function (e) {
    const distance = parseFloat(e.detail.value) || '';
    this.setData({
      'runningRecord.distance': distance
    });
    
    // 计算配速
    this.calculatePace();
  },

  /**
   * 时间输入事件处理
   * @param {Object} e 事件对象
   */
  onTimeInput: function (e) {
    const time = parseFloat(e.detail.value) || '';
    this.setData({
      'runningRecord.time': time
    });
    
    // 计算配速
    this.calculatePace();
  },

  /**
   * 心率输入事件处理
   * @param {Object} e 事件对象
   */
  onHeartRateInput: function (e) {
    const heartRate = parseInt(e.detail.value) || '';
    this.setData({
      'runningRecord.heartRate': heartRate
    });
  },

  /**
   * 训练类型选择事件处理
   * @param {Object} e 事件对象
   */
  onTrainingTypeChange: function (e) {
    const index = e.detail.value;
    const trainingTypeText = this.data.trainingTypeOptions[index];
    const trainingType = this.data.trainingTypeMap[trainingTypeText];
    
    this.setData({
      trainingTypeIndex: index,
      'runningRecord.trainingType': trainingType
    });
  },

  /**
   * 备注输入事件处理
   * @param {Object} e 事件对象
   */
  onNotesInput: function (e) {
    this.setData({
      'runningRecord.notes': e.detail.value
    });
  },

  /**
   * 计算配速
   */
  calculatePace: function () {
    const distance = this.data.runningRecord.distance;
    const time = this.data.runningRecord.time;
    
    if (distance && time) {
      // 计算配速（分钟/公里）
      const paceMinutes = time / distance;
      const minutes = Math.floor(paceMinutes);
      const seconds = Math.round((paceMinutes - minutes) * 60);
      const pace = `${minutes.toString().padStart(2, '0')}:${seconds.toString().padStart(2, '0')}`;
      
      this.setData({
        'runningRecord.pace': pace
      });
    } else {
      this.setData({
        'runningRecord.pace': '--:--' // 无法计算配速时显示默认值
      });
    }
  },

  /**
   * 提交跑步打卡
   */
  submitRunningRecord: function () {
    const runningRecord = this.data.runningRecord;
    
    // 表单验证
    if (!this.validateForm(runningRecord)) {
      return;
    }
    
    // 显示加载提示
    wx.showLoading({
      title: '提交中...',
      mask: true
    });
    
    const app = getApp();
    const runnerInfo = app.globalData.runnerInfo;
    
    if (!runnerInfo || !runnerInfo.id) {
      wx.hideLoading();
      wx.showToast({
        title: '请先完善跑者信息',
        icon: 'none'
      });
      return;
    }
    
    // 准备提交数据
    const submitData = {
      runnerId: runnerInfo.id,
      distance: runningRecord.distance,
      duration: Math.round(runningRecord.time * 60), // 转换为秒
      pace: runningRecord.pace,
      heartRate: runningRecord.heartRate || null,
      trainingType: runningRecord.trainingType,
      notes: runningRecord.notes
    };
    
    // 调用API提交打卡数据
    app.request({
      url: '/running-record',
      method: 'POST',
      data: submitData,
      success: (res) => {
        wx.hideLoading();
        
        wx.showToast({
          title: '打卡成功',
          icon: 'success'
        });
        
        // 重置表单
        this.resetForm();
        
        // 返回上一页
        setTimeout(() => {
          wx.navigateBack();
        }, 1500);
      },
      fail: (error) => {
        wx.hideLoading();
        wx.showToast({
          title: '提交失败，请重试',
          icon: 'none'
        });
        console.error('提交打卡失败:', error);
      }
    });
  },

  /**
   * 表单验证
   * @param {Object} runningRecord 跑步记录
   * @return {boolean} 验证结果
   */
  validateForm: function (runningRecord) {
    if (!runningRecord.distance || runningRecord.distance <= 0) {
      wx.showToast({
        title: '请输入有效的距离',
        icon: 'none'
      });
      return false;
    }
    
    if (!runningRecord.time || runningRecord.time <= 0) {
      wx.showToast({
        title: '请输入有效的时间',
        icon: 'none'
      });
      return false;
    }
    
    return true;
  },

  /**
   * 重置表单
   */
  resetForm: function () {
    this.setData({
      runningRecord: {
        distance: '',
        time: '',
        pace: '',
        heartRate: '',
        trainingType: this.data.trainingTypeMap[this.data.trainingTypeOptions[0]],
        notes: ''
      },
      trainingTypeIndex: 0
    });
  }
});
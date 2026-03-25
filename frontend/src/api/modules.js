import api from './index'

export const wordApi = {
  // 获取单词列表
  getList: (params) => api.get('/word/list', { params }),
  
  // 获取核心词汇
  getCoreWords: (limit = 50) => api.get('/word/core', { params: { limit } }),
  
  // 获取单词详情
  getDetail: (id) => api.get(`/word/${id}/detail`),
  
  // 搜索单词
  search: (keyword) => api.get('/word/search/like', { params: { keyword } })
}

export const studyApi = {
  // 获取今日复习单词
  getReviewWords: (userId) => api.get(`/study/review/${userId}`),
  
  // 开始学习
  startLearning: (userId, wordId) => api.post('/study/start', null, {
    params: { userId, wordId }
  }),
  
  // 答对
  markCorrect: (recordId) => api.post(`/study/correct/${recordId}`),
  
  // 答错
  markWrong: (recordId) => api.post(`/study/wrong/${recordId}`),
  
  // 获取统计
  getStatistics: (userId) => api.get(`/study/statistics/${userId}`)
}

export const notebookApi = {
  // 获取生词本
  getList: (userId) => api.get(`/notebook/${userId}`),
  
  // 添加到生词本
  add: (userId, wordId, note) => api.post('/notebook/add', null, {
    params: { userId, wordId, note }
  }),
  
  // 从生词本移除
  remove: (userId, wordId) => api.post('/notebook/remove', null, {
    params: { userId, wordId }
  }),
  
  // 标记为掌握
  markMastered: (notebookId) => api.post(`/notebook/master/${notebookId}`)
}

export const checkinApi = {
  // 今日打卡
  checkin: (userId, studyCount, studyDuration) => api.post(`/checkin/${userId}`, null, {
    params: { studyCount, studyDuration }
  }),
  
  // 获取今日打卡
  getToday: (userId) => api.get(`/checkin/today/${userId}`),
  
  // 获取月打卡记录
  getMonth: (userId, month) => api.get(`/checkin/month/${userId}`, {
    params: { month }
  }),
  
  // 获取连续打卡天数
  getConsecutive: (userId) => api.get(`/checkin/consecutive/${userId}`)
}

export const importApi = {
  // 导入单词文件
  importWords: (file, userId) => {
    const formData = new FormData()
    formData.append('file', file)
    formData.append('userId', userId)
    return api.post('/import/words', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    })
  }
}

export const systemApi = {
  // 系统状态
  health: () => api.get('/system/health'),
  
  // 获取发音配置
  getAudioConfig: () => api.get('/system/audio-config')
}

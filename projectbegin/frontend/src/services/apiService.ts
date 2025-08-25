// src/services/apiService.ts
import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/v1/api'

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 添加请求拦截器
apiClient.interceptors.request.use(
  (config: any) => {
    console.log('🚀 发送API请求:', config.method?.toUpperCase(), config.url);
    console.log('📦 请求数据:', config.data);
    const token = localStorage.getItem('accessToken')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error: any) => {
    console.error('❌ 请求错误:', error);
    return Promise.reject(error)
  }
)

// 添加响应拦截器
apiClient.interceptors.response.use(
  (response: any) => {
    console.log('✅ API响应成功:', response.status, response.data);
    return response
  },
  (error: any) => {
    console.error('❌ API响应错误:', error);
    console.error('📊 错误状态码:', error.response?.status);
    console.error('📋 错误数据:', error.response?.data);
    if (error.response?.status === 401) {
      localStorage.removeItem('accessToken')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

// 节日相关API
export const holidayApi = {
  getAllHolidays: () => apiClient.get('/holidays'),
  getHolidayById: (id: number) => apiClient.get(`/holidays/${id}`),
  createHoliday: (data: any) => apiClient.post('/holidays', data),
  updateHoliday: (id: number, data: any) => apiClient.put(`/holidays/${id}`, data),
  deleteHoliday: (id: number) => apiClient.delete(`/holidays/${id}`)
}

// 好友相关API
export const friendApi = {
  getAllFriends: () => apiClient.get('/friends'),
  getFriendById: (id: number) => apiClient.get(`/friends/${id}`),
  createFriend: (data: any) => apiClient.post('/friends', data),
  updateFriend: (id: number, data: any) => apiClient.put(`/friends/${id}`, data),
  deleteFriend: (id: number) => apiClient.delete(`/friends/${id}`),
  toggleFavorite: (id: number, isFavorite: boolean) => apiClient.put(`/friends/${id}/favorite`, { isFavorite }),
  // 好友分组相关API
  getAllGroups: () => apiClient.get('/friends/groups'),
  createGroup: (data: any) => apiClient.post('/friends/groups', data),
  updateGroup: (id: number, data: any) => apiClient.put(`/friends/groups/${id}`, data),
  deleteGroup: (id: number) => apiClient.delete(`/friends/groups/${id}`)
}

// 问候模板相关API
export const templateApi = {
  getAllTemplates: () => apiClient.get('/templates'),
  getTemplateById: (id: number) => apiClient.get(`/templates/${id}`),
  createTemplate: (data: any) => apiClient.post('/templates', data),
  updateTemplate: (id: number, data: any) => apiClient.put(`/templates/${id}`, data),
  deleteTemplate: (id: number) => apiClient.delete(`/templates/${id}`),
  getPublicTemplates: () => apiClient.get('/templates/public'),
  getTemplatesByHoliday: (holidayId: number) => apiClient.get(`/templates/holiday/${holidayId}`),
  getTemplatesByCategory: (category: string) => apiClient.get(`/templates/category/${category}`),
  incrementUsageCount: (id: number) => apiClient.post(`/templates/${id}/usage`)
}

// 邮件日志相关API
export const emailLogApi = {
  getEmailLogs: (params?: any) => apiClient.get('/email-logs', { params }),
  getEmailLogById: (id: number) => apiClient.get(`/email-logs/${id}`),
  retrySendEmail: (id: number) => apiClient.put(`/email-logs/${id}/retry`)
}

// 邮件测试发送API
export const testEmailApi = {
  sendTestEmail: (data: any) => apiClient.post('/email/test-send', data),
  sendBulkTestEmail: (data: any) => apiClient.post('/email/test-send/bulk', data),
  sendSimpleTest: (data: any) => apiClient.post('/email/send-simple-test', data)
}

export default apiClient
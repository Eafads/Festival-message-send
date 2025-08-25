<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">邮件发送记录</h1>
        <button
          @click="refreshLogs"
          class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
        >
          刷新
        </button>
      </div>

      <!-- 筛选条件 -->
      <div class="mb-6">
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div>
            <label for="status" class="block text-sm font-medium text-gray-700">发送状态</label>
            <select
              v-model="filterStatus"
              id="status"
              class="mt-1 block w-full pl-3 pr-10 py-2 text-base border-gray-300 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm rounded-md"
            >
              <option value="">全部状态</option>
              <option value="SENT">已发送</option>
              <option value="FAILED">发送失败</option>
              <option value="PENDING">待发送</option>
            </select>
          </div>
          
          <div>
            <label for="startDate" class="block text-sm font-medium text-gray-700">开始日期</label>
            <input
              v-model="startDate"
              type="date"
              id="startDate"
              class="mt-1 block w-full border-gray-300 rounded-md shadow-sm focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
            />
          </div>
          
          <div>
            <label for="endDate" class="block text-sm font-medium text-gray-700">结束日期</label>
            <input
              v-model="endDate"
              type="date"
              id="endDate"
              class="mt-1 block w-full border-gray-300 rounded-md shadow-sm focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
            />
          </div>
        </div>
        
        <div class="mt-4">
          <button
            @click="applyFilters"
            class="inline-flex items-center px-4 py-2 border border-transparent text-sm font-medium rounded-md shadow-sm text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
          >
            应用筛选
          </button>
          <button
            @click="clearFilters"
            class="ml-2 inline-flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-md shadow-sm text-gray-700 bg-white hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
          >
            清除筛选
          </button>
        </div>
      </div>

      <!-- 邮件日志列表 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-md">
        <ul class="divide-y divide-gray-200">
          <li v-for="log in emailLogs" :key="log.id">
            <div class="px-4 py-4 flex items-center sm:px-6">
              <div class="min-w-0 flex-1 sm:flex sm:items-center sm:justify-between">
                <div class="truncate">
                  <div class="flex text-sm">
                    <p class="font-medium text-indigo-600 truncate">{{ log.subject }}</p>
                    <p class="ml-1 flex-shrink-0 font-normal text-gray-500">
                      ({{ formatDate(log.createdAt) }})
                    </p>
                  </div>
                  <div class="mt-2 flex">
                    <div class="flex items-center text-sm text-gray-500">
                      <template v-if="log.status === 'SENT'">
                        <CheckCircleIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-green-400" />
                        <span class="text-green-600">已发送</span>
                      </template>
                      <template v-else-if="log.status === 'FAILED'">
                        <XCircleIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-red-400" />
                        <span class="text-red-600">发送失败</span>
                      </template>
                      <template v-else>
                        <ClockIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-yellow-400" />
                        <span class="text-yellow-600">待发送</span>
                      </template>
                    </div>
                  </div>
                  <div class="mt-2 text-sm text-gray-500">
                    <p>收件人: {{ getFriendName(log.friendId) }}</p>
                    <p v-if="log.errorMessage" class="text-red-500 mt-1">错误信息: {{ log.errorMessage }}</p>
                  </div>
                </div>
              </div>
              <div class="ml-5 flex-shrink-0">
                <button
                  v-if="log.status === 'FAILED'"
                  @click="retrySend(log.id)"
                  class="text-indigo-600 hover:text-indigo-900 mr-3"
                >
                  重试
                </button>
              </div>
            </div>
          </li>
        </ul>
      </div>

      <!-- 错误提示 -->
      <div v-if="error" class="mt-4 rounded-md bg-red-50 p-4">
        <div class="flex">
          <div class="flex-shrink-0">
            <XCircleIcon class="h-5 w-5 text-red-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-red-800">
              错误
            </h3>
            <div class="mt-2 text-sm text-red-700">
              <p>{{ error }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 加载提示 -->
      <div v-if="loading" class="mt-4 flex justify-center">
        <div class="animate-spin rounded-full h-8 w-8 border-b-2 border-indigo-600"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { CheckCircleIcon, XCircleIcon, ClockIcon } from '@heroicons/vue/24/outline'
import { emailLogApi } from '@/services/apiService'

// 邮件日志数据类型
interface EmailLog {
  id: number
  userId: number
  friendId: number
  greetingId: number
  subject: string
  content: string
  status: string
  errorMessage: string
  sentAt: string
  retryCount: number
  createdAt: string
}

// 好友数据类型
interface Friend {
  id: number
  nickname: string
}

// 响应式数据
const emailLogs = ref<EmailLog[]>([])
const friends = ref<Friend[]>([])
const loading = ref(false)
const error = ref('')
const filterStatus = ref('')
const startDate = ref('')
const endDate = ref('')

// 格式化日期
const formatDate = (dateString: string) => {
  const date = new Date(dateString)
  return date.toLocaleString('zh-CN')
}

// 获取好友名称（简化实现）
const getFriendName = (friendId: number) => {
  const friend = friends.value.find(f => f.id === friendId)
  return friend ? friend.nickname : `好友 ${friendId}`
}

// 获取所有邮件日志
const fetchEmailLogs = async () => {
  loading.value = true
  error.value = ''
  
  try {
    const params: any = {}
    if (filterStatus.value) params.status = filterStatus.value
    if (startDate.value) params.startDate = new Date(startDate.value).toISOString()
    if (endDate.value) params.endDate = new Date(endDate.value).toISOString()
    
    const response = await emailLogApi.getEmailLogs(params)
    emailLogs.value = response.data || []
  } catch (err: any) {
    error.value = '获取邮件日志失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取邮件日志失败:', err)
  } finally {
    loading.value = false
  }
}

// 刷新日志
const refreshLogs = () => {
  fetchEmailLogs()
}

// 应用筛选
const applyFilters = () => {
  fetchEmailLogs()
}

// 清除筛选
const clearFilters = () => {
  filterStatus.value = ''
  startDate.value = ''
  endDate.value = ''
  fetchEmailLogs()
}

// 重试发送邮件
const retrySend = async (id: number) => {
  loading.value = true
  error.value = ''
  
  try {
    await emailLogApi.retrySendEmail(id)
    // 重新获取邮件日志
    await fetchEmailLogs()
  } catch (err: any) {
    error.value = '重试发送邮件失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('重试发送邮件失败:', err)
  } finally {
    loading.value = false
  }
}

// 组件挂载时获取数据
onMounted(() => {
  fetchEmailLogs()
  // 模拟获取好友数据
  friends.value = [
    { id: 1, nickname: '张三' },
    { id: 2, nickname: '李四' },
    { id: 3, nickname: '王五' }
  ]
})
</script>
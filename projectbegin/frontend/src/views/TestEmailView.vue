<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">邮件发送测试</h1>
        <button
          @click="sendTestEmail"
          :disabled="!canSend || loading"
          :class="[
            'px-4 py-2 rounded-md text-sm font-medium focus:outline-none focus:ring-2 focus:ring-offset-2',
            canSend && !loading
              ? 'bg-green-600 text-white hover:bg-green-700 focus:ring-green-500' 
              : 'bg-gray-400 text-gray-200 cursor-not-allowed'
          ]"
        >
          {{ loading ? '发送中...' : '发送测试邮件' }}
        </button>
      </div>

      <!-- 设置说明 -->
      <div class="bg-blue-50 border border-blue-200 rounded-md p-4 mb-6">
        <div class="flex">
          <div class="flex-shrink-0">
            <InformationCircleIcon class="h-5 w-5 text-blue-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-blue-800">测试说明</h3>
            <div class="mt-2 text-sm text-blue-700">
              <p>在此页面可以测试邮件发送功能。选择好友和模板，点击发送按钮即可发送测试邮件。</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 好友选择 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">选择测试好友</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">选择要发送测试邮件的好友</p>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <div class="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
              <div
                v-for="friend in friends"
                :key="friend.id"
                @click="toggleFriendSelection(friend)"
                :class="[
                  'relative rounded-lg border p-4 cursor-pointer transition-all duration-200 transform hover:scale-105',
                  selectedFriends.some(f => f.id === friend.id) 
                    ? 'border-indigo-500 bg-indigo-50 shadow-md' 
                    : 'border-gray-300 hover:border-indigo-300 hover:bg-gray-50'
                ]"
              >
                <div class="flex items-center">
                  <div class="flex-shrink-0">
                    <div 
                      :class="[
                        'h-8 w-8 rounded-full flex items-center justify-center',
                        selectedFriends.some(f => f.id === friend.id)
                          ? 'bg-indigo-600 text-white'
                          : 'bg-gray-300 text-gray-700'
                      ]"
                    >
                      <span class="text-xs font-medium">{{ getInitials(friend.nickname) }}</span>
                    </div>
                  </div>
                  <div class="ml-3 flex-1">
                    <h4 class="text-sm font-medium text-gray-900">{{ friend.nickname }}</h4>
                    <p class="text-sm text-gray-500">{{ friend.email || '暂无邮箱' }}</p>
                  </div>
                </div>
                
                <!-- 选中状态指示器 -->
                <div 
                  v-if="selectedFriends.some(f => f.id === friend.id)" 
                  class="absolute top-2 right-2"
                >
                  <div class="bg-indigo-600 text-white rounded-full p-1">
                    <CheckCircleIcon class="h-4 w-4" />
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 选中好友的总结 -->
            <div v-if="selectedFriends.length > 0" class="mt-6 p-4 bg-green-50 border border-green-200 rounded-lg">
              <h4 class="text-sm font-medium text-green-800 mb-2">
                已选择 {{ selectedFriends.length }} 位好友:
              </h4>
              <div class="flex flex-wrap gap-2">
                <span 
                  v-for="friend in selectedFriends" 
                  :key="friend.id"
                  class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-green-100 text-green-800"
                >
                  {{ friend.nickname }}
                  <button 
                    @click.stop="toggleFriendSelection(friend)"
                    class="ml-1 text-green-600 hover:text-green-800"
                  >
                    ×
                  </button>
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 模板选择 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">选择测试模板</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">选择要发送的邮件模板</p>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <div class="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
              <div
                v-for="template in templates"
                :key="template.id"
                @click="selectTemplate(template)"
                :class="[
                  'relative rounded-lg border p-4 cursor-pointer transition-all duration-200 transform hover:scale-105',
                  selectedTemplate?.id === template.id 
                    ? 'border-indigo-500 bg-indigo-50 shadow-md' 
                    : 'border-gray-300 hover:border-indigo-300 hover:bg-gray-50'
                ]"
              >
                <div class="flex items-start">
                  <div class="flex-shrink-0">
                    <div 
                      :class="[
                        'h-8 w-8 rounded-full flex items-center justify-center',
                        selectedTemplate?.id === template.id
                          ? 'bg-indigo-600 text-white'
                          : 'bg-gray-300 text-gray-700'
                      ]"
                    >
                      <DocumentTextIcon class="h-4 w-4" />
                    </div>
                  </div>
                  <div class="ml-3 flex-1">
                    <h4 class="text-sm font-medium text-gray-900">{{ template.name }}</h4>
                    <p class="text-xs text-gray-500 mt-1">{{ template.category }}</p>
                    <div class="mt-2">
                      <p class="text-sm text-gray-600 line-clamp-2">{{ template.content }}</p>
                    </div>
                  </div>
                </div>
                
                <!-- 选中状态指示器 -->
                <div 
                  v-if="selectedTemplate?.id === template.id" 
                  class="absolute top-2 right-2"
                >
                  <div class="bg-indigo-600 text-white rounded-full p-1">
                    <CheckCircleIcon class="h-4 w-4" />
                  </div>
                </div>
              </div>
            </div>
            
            <!-- 选中模板的预览 -->
            <div v-if="selectedTemplate" class="mt-6 p-4 bg-blue-50 border border-blue-200 rounded-lg">
              <h4 class="text-sm font-medium text-blue-800 mb-2">已选择模板: {{ selectedTemplate.name }}</h4>
              <div class="bg-white p-3 rounded border">
                <p class="text-sm text-gray-700">{{ selectedTemplate.content }}</p>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 发送结果 -->
      <div v-if="sendResults.length > 0" class="bg-white shadow overflow-hidden sm:rounded-lg">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">发送结果</h3>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <div class="space-y-3">
              <div
                v-for="result in sendResults"
                :key="result.friend"
                :class="[
                  'p-3 rounded-lg border',
                  result.success 
                    ? 'bg-green-50 border-green-200' 
                    : 'bg-red-50 border-red-200'
                ]"
              >
                <div class="flex items-center">
                  <CheckCircleIcon v-if="result.success" class="h-5 w-5 text-green-400 mr-2" />
                  <XCircleIcon v-else class="h-5 w-5 text-red-400 mr-2" />
                  <span class="text-sm font-medium" :class="result.success ? 'text-green-800' : 'text-red-800'">
                    {{ result.friend }}
                  </span>
                  <span class="ml-2 text-sm" :class="result.success ? 'text-green-600' : 'text-red-600'">
                    {{ result.success ? '发送成功' : `发送失败: ${result.error}` }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 错误提示 -->
      <div v-if="error" class="mt-4 rounded-md bg-red-50 p-4">
        <div class="flex">
          <div class="flex-shrink-0">
            <XCircleIcon class="h-5 w-5 text-red-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-red-800">错误</h3>
            <div class="mt-2 text-sm text-red-700">
              <p>{{ error }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 成功提示 -->
      <div v-if="success" class="mt-4 rounded-md bg-green-50 p-4">
        <div class="flex">
          <div class="flex-shrink-0">
            <CheckCircleIcon class="h-5 w-5 text-green-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-green-800">成功</h3>
            <div class="mt-2 text-sm text-green-700">
              <p>{{ success }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { 
  CheckCircleIcon, 
  XCircleIcon, 
  InformationCircleIcon,
  DocumentTextIcon
} from '@heroicons/vue/24/outline'
import { friendApi, templateApi, testEmailApi } from '@/services/apiService'

// 数据类型
interface Friend {
  id: number
  nickname: string
  email: string
  phone: string
  groupId: number | null
  isFavorite: boolean
  notes: string
}

interface Template {
  id: number
  name: string
  content: string
  styleType: string
  category: string
  holidayId: number | null
  isActive: boolean
  language: string
  isPublic: boolean
  usageCount: number
  createdBy: number
}

interface SendResult {
  friend: string
  success: boolean
  error?: string
}

// 响应式数据
const friends = ref<Friend[]>([])
const templates = ref<Template[]>([])
const selectedFriends = ref<Friend[]>([])
const selectedTemplate = ref<Template | null>(null)
const loading = ref(false)
const error = ref('')
const success = ref('')
const sendResults = ref<SendResult[]>([])

// 计算属性：是否可以发送
const canSend = computed(() => {
  return selectedFriends.value.length > 0 && selectedTemplate.value
})

// 获取姓名首字母
const getInitials = (name: string) => {
  return name.charAt(0).toUpperCase()
}

// 切换好友选择
const toggleFriendSelection = (friend: Friend) => {
  const index = selectedFriends.value.findIndex(f => f.id === friend.id)
  if (index > -1) {
    selectedFriends.value.splice(index, 1)
  } else {
    selectedFriends.value.push(friend)
  }
}

// 选择模板
const selectTemplate = (template: Template) => {
  selectedTemplate.value = template
}

// 获取所有好友
const fetchFriends = async () => {
  loading.value = true
  error.value = ''
  
  try {
    const response = await friendApi.getAllFriends()
    friends.value = response.data || []
  } catch (err: any) {
    error.value = '获取好友列表失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取好友列表失败:', err)
  } finally {
    loading.value = false
  }
}

// 获取所有模板
const fetchTemplates = async () => {
  loading.value = true
  error.value = ''
  
  try {
    const response = await templateApi.getAllTemplates()
    templates.value = response.data || []
  } catch (err: any) {
    error.value = '获取模板列表失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取模板列表失败:', err)
  } finally {
    loading.value = false
  }
}

// 发送测试邮件
const sendTestEmail = async () => {
  if (!canSend.value) {
    error.value = '请先选择好友和模板'
    return
  }

  loading.value = true
  error.value = ''
  success.value = ''
  sendResults.value = []

  try {
    // 为每个选中的好友发送测试邮件
    const promises = selectedFriends.value.map(async (friend) => {
      const emailData = {
        friendId: friend.id,
        templateId: selectedTemplate.value!.id,
        subject: `测试邮件 - 问候`,
        content: selectedTemplate.value!.content.replace(/{name}/g, friend.nickname),
        isTest: true
      }

      try {
        // 调用真实的测试发送API
        const response = await testEmailApi.sendTestEmail(emailData)
        return { 
          success: response.data.success, 
          friend: friend.nickname, 
          data: response.data,
          error: response.data.message
        }
      } catch (err: any) {
        return { 
          success: false, 
          friend: friend.nickname, 
          error: err.response?.data?.message || err.message 
        }
      }
    })

    const results = await Promise.all(promises)
    sendResults.value = results.map(r => ({
      friend: r.friend,
      success: r.success,
      error: r.error
    }))

    const successCount = results.filter(r => r.success).length
    const failCount = results.length - successCount

    if (failCount === 0) {
      success.value = `测试邮件发送成功！已向 ${successCount} 位好友发送测试邮件。`
    } else {
      success.value = `测试邮件发送完成：成功 ${successCount} 个，失败 ${failCount} 个。`
    }

    // 5秒后清除成功消息
    setTimeout(() => {
      success.value = ''
    }, 5000)

  } catch (err: any) {
    error.value = '测试发送失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('测试发送失败:', err)
  } finally {
    loading.value = false
  }
}

// 移除模拟API
// const testSendEmailApi = async (data: any) => {
//   // 这里需要调用后端的测试发送API
//   // 暂时使用模拟API
//   return new Promise((resolve, reject) => {
//     setTimeout(() => {
//       // 模拟90%的成功率
//       if (Math.random() > 0.1) {
//         resolve({ message: '发送成功' })
//       } else {
//         reject(new Error('发送失败：网络错误'))
//       }
//     }, 1000)
//   })
// }

// 组件挂载时获取数据
onMounted(() => {
  fetchFriends()
  fetchTemplates()
})
</script>

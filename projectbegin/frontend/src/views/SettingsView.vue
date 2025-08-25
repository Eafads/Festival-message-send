<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">系统设置</h1>
      </div>

      <!-- 设置表单 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-lg">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">邮件服务器设置</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">配置用于发送问候邮件的SMTP服务器</p>
        </div>
        <div class="border-t border-gray-200">
          <form @submit.prevent="saveSettings">
            <div class="px-4 py-5 sm:p-6">
              <div class="grid grid-cols-1 gap-y-6 gap-x-4 sm:grid-cols-6">
                <div class="sm:col-span-3">
                  <label for="smtpHost" class="block text-sm font-medium text-gray-700">
                    SMTP服务器地址
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.smtpHost"
                      type="text"
                      name="smtpHost"
                      id="smtpHost"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="smtp.example.com"
                    />
                  </div>
                </div>

                <div class="sm:col-span-3">
                  <label for="smtpPort" class="block text-sm font-medium text-gray-700">
                    SMTP端口
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.smtpPort"
                      type="number"
                      name="smtpPort"
                      id="smtpPort"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="587"
                    />
                  </div>
                </div>

                <div class="sm:col-span-3">
                  <label for="smtpUsername" class="block text-sm font-medium text-gray-700">
                    用户名
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.smtpUsername"
                      type="text"
                      name="smtpUsername"
                      id="smtpUsername"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="your-email@example.com"
                    />
                  </div>
                </div>

                <div class="sm:col-span-3">
                  <label for="smtpPassword" class="block text-sm font-medium text-gray-700">
                    密码
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.smtpPassword"
                      type="password"
                      name="smtpPassword"
                      id="smtpPassword"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="••••••••"
                    />
                  </div>
                </div>

                <div class="sm:col-span-6">
                  <div class="flex items-center">
                    <input
                      v-model="settings.smtpUseSSL"
                      id="smtpUseSSL"
                      name="smtpUseSSL"
                      type="checkbox"
                      class="h-4 w-4 text-indigo-600 focus:ring-indigo-500 border-gray-300 rounded"
                    />
                    <label for="smtpUseSSL" class="ml-2 block text-sm text-gray-900">
                      使用SSL加密连接
                    </label>
                  </div>
                </div>

                <div class="sm:col-span-6">
                  <label for="senderEmail" class="block text-sm font-medium text-gray-700">
                    发件人邮箱
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.senderEmail"
                      type="email"
                      name="senderEmail"
                      id="senderEmail"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="your-email@example.com"
                    />
                  </div>
                </div>

                <div class="sm:col-span-6">
                  <label for="senderName" class="block text-sm font-medium text-gray-700">
                    发件人名称
                  </label>
                  <div class="mt-1">
                    <input
                      v-model="settings.senderName"
                      type="text"
                      name="senderName"
                      id="senderName"
                      class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                      placeholder="您的姓名"
                    />
                  </div>
                </div>
              </div>
            </div>
            <div class="px-4 py-3 bg-gray-50 text-right sm:px-6">
              <button
                type="submit"
                class="inline-flex justify-center py-2 px-4 border border-transparent shadow-sm text-sm font-medium rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
              >
                保存设置
              </button>
            </div>
          </form>
        </div>
      </div>

      <!-- 测试连接 -->
      <div class="mt-6 bg-white shadow overflow-hidden sm:rounded-lg">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">测试连接</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">测试SMTP服务器连接配置</p>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <div class="flex items-center">
              <button
                @click="testConnection"
                :disabled="testing"
                class="inline-flex items-center px-4 py-2 border border-transparent text-sm font-medium rounded-md shadow-sm text-white bg-green-600 hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500 disabled:opacity-50"
              >
                <ArrowPathIcon v-if="testing" class="h-4 w-4 mr-2 animate-spin" />
                {{ testing ? '测试中...' : '测试连接' }}
              </button>
              <div v-if="testResult" class="ml-4">
                <div v-if="testResult.success" class="flex items-center text-green-600">
                  <CheckCircleIcon class="h-5 w-5 mr-1" />
                  <span>连接成功</span>
                </div>
                <div v-else class="flex items-center text-red-600">
                  <XCircleIcon class="h-5 w-5 mr-1" />
                  <span>连接失败: {{ testResult.message }}</span>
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
            <h3 class="text-sm font-medium text-red-800">
              错误
            </h3>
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
            <h3 class="text-sm font-medium text-green-800">
              成功
            </h3>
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
import { ref, onMounted } from 'vue'
import { ArrowPathIcon, CheckCircleIcon, XCircleIcon } from '@heroicons/vue/24/outline'

// 设置数据类型
interface Settings {
  smtpHost: string
  smtpPort: number
  smtpUsername: string
  smtpPassword: string
  smtpUseSSL: boolean
  senderEmail: string
  senderName: string
}

// 测试结果类型
interface TestResult {
  success: boolean
  message: string
}

// 响应式数据
const settings = ref<Settings>({
  smtpHost: '',
  smtpPort: 587,
  smtpUsername: '',
  smtpPassword: '',
  smtpUseSSL: false,
  senderEmail: '',
  senderName: ''
})

const loading = ref(false)
const testing = ref(false)
const error = ref('')
const success = ref('')
const testResult = ref<TestResult | null>(null)

// 保存设置
const saveSettings = async () => {
  loading.value = true
  error.value = ''
  success.value = ''
  
  try {
    // 在实际应用中，这里会调用API保存设置
    // 暂时使用localStorage模拟保存
    localStorage.setItem('emailSettings', JSON.stringify(settings.value))
    success.value = '设置已保存'
    
    // 3秒后清除成功消息
    setTimeout(() => {
      success.value = ''
    }, 3000)
  } catch (err: any) {
    error.value = '保存设置失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('保存设置失败:', err)
  } finally {
    loading.value = false
  }
}

// 测试连接
const testConnection = async () => {
  testing.value = true
  testResult.value = null
  error.value = ''
  
  try {
    // 在实际应用中，这里会调用API测试连接
    // 暂时模拟测试结果
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 模拟测试结果（80%概率成功）
    const isSuccess = Math.random() > 0.2
    testResult.value = {
      success: isSuccess,
      message: isSuccess ? '连接成功' : '连接失败，请检查配置'
    }
  } catch (err: any) {
    testResult.value = {
      success: false,
      message: '测试连接失败: ' + (err.response?.data?.message || err.message || '未知错误')
    }
    error.value = '测试连接失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('测试连接失败:', err)
  } finally {
    testing.value = false
  }
}

// 组件挂载时加载设置
onMounted(() => {
  // 从localStorage加载设置
  const savedSettings = localStorage.getItem('emailSettings')
  if (savedSettings) {
    try {
      settings.value = { ...settings.value, ...JSON.parse(savedSettings) }
    } catch (e) {
      console.error('加载设置失败:', e)
    }
  }
})
</script>
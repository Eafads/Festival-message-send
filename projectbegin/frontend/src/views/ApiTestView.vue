<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <h1 class="text-2xl font-bold text-gray-900 mb-6">API联调测试</h1>
      
      <div class="grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-3">
        <!-- 节日API测试 -->
        <div class="bg-white shadow rounded-lg p-6">
          <h2 class="text-lg font-medium text-gray-900 mb-4">节日API测试</h2>
          <div class="space-y-4">
            <button
              @click="testGetHolidays"
              :disabled="loading.holidays"
              class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:opacity-50"
            >
              {{ loading.holidays ? '测试中...' : '获取节日列表' }}
            </button>
            <div v-if="results.holidays" class="mt-2 p-3 bg-gray-50 rounded-md">
              <p class="text-sm text-gray-600">{{ results.holidays }}</p>
            </div>
          </div>
        </div>

        <!-- 好友API测试 -->
        <div class="bg-white shadow rounded-lg p-6">
          <h2 class="text-lg font-medium text-gray-900 mb-4">好友API测试</h2>
          <div class="space-y-4">
            <button
              @click="testGetFriends"
              :disabled="loading.friends"
              class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:opacity-50"
            >
              {{ loading.friends ? '测试中...' : '获取好友列表' }}
            </button>
            <div v-if="results.friends" class="mt-2 p-3 bg-gray-50 rounded-md">
              <p class="text-sm text-gray-600">{{ results.friends }}</p>
            </div>
          </div>
        </div>

        <!-- 模板API测试 -->
        <div class="bg-white shadow rounded-lg p-6">
          <h2 class="text-lg font-medium text-gray-900 mb-4">模板API测试</h2>
          <div class="space-y-4">
            <button
              @click="testGetTemplates"
              :disabled="loading.templates"
              class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 disabled:opacity-50"
            >
              {{ loading.templates ? '测试中...' : '获取模板列表' }}
            </button>
            <div v-if="results.templates" class="mt-2 p-3 bg-gray-50 rounded-md">
              <p class="text-sm text-gray-600">{{ results.templates }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 错误信息 -->
      <div v-if="error" class="mt-6 rounded-md bg-red-50 p-4">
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

      <!-- 成功信息 -->
      <div v-if="success" class="mt-6 rounded-md bg-green-50 p-4">
        <div class="flex">
          <div class="flex-shrink-0">
            <CheckCircleIcon class="h-5 w-5 text-green-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-green-800">
              测试成功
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
import { ref } from 'vue'
import { XCircleIcon, CheckCircleIcon } from '@heroicons/vue/24/outline'
import { holidayApi, friendApi, templateApi } from '../services/apiService'

// 响应式数据
const loading = ref({
  holidays: false,
  friends: false,
  templates: false
})

const results = ref({
  holidays: '',
  friends: '',
  templates: ''
})

const error = ref('')
const success = ref('')

// 测试获取节日列表
const testGetHolidays = async () => {
  loading.value.holidays = true
  error.value = ''
  success.value = ''
  results.value.holidays = ''
  
  try {
    const response = await holidayApi.getAllHolidays()
    results.value.holidays = `成功获取 ${response.data.length} 个节日`
    success.value = '节日API测试成功'
  } catch (err) {
    error.value = '节日API测试失败: ' + (err as Error).message
    console.error('节日API测试失败:', err)
  } finally {
    loading.value.holidays = false
  }
}

// 测试获取好友列表
const testGetFriends = async () => {
  loading.value.friends = true
  error.value = ''
  success.value = ''
  results.value.friends = ''
  
  try {
    const response = await friendApi.getAllFriends()
    results.value.friends = `成功获取 ${response.data.length} 个好友`
    success.value = '好友API测试成功'
  } catch (err) {
    error.value = '好友API测试失败: ' + (err as Error).message
    console.error('好友API测试失败:', err)
  } finally {
    loading.value.friends = false
  }
}

// 测试获取模板列表
const testGetTemplates = async () => {
  loading.value.templates = true
  error.value = ''
  success.value = ''
  results.value.templates = ''
  
  try {
    const response = await templateApi.getAllTemplates()
    results.value.templates = `成功获取 ${response.data.length} 个模板`
    success.value = '模板API测试成功'
  } catch (err) {
    error.value = '模板API测试失败: ' + (err as Error).message
    console.error('模板API测试失败:', err)
  } finally {
    loading.value.templates = false
  }
}
</script>
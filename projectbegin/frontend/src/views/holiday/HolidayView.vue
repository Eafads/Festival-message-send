<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <!-- 移除调试信息 -->
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">节日管理</h1>
        <button
          @click="openCreateModal"
          class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
        >
          添加节日
        </button>
      </div>

      <!-- 节日列表 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-md">
        <ul class="divide-y divide-gray-200">
          <li v-for="holiday in holidays" :key="holiday.id">
            <div class="px-4 py-4 flex items-center sm:px-6">
              <div class="min-w-0 flex-1 sm:flex sm:items-center sm:justify-between">
                <div class="truncate">
                  <div class="flex text-sm">
                    <p class="font-medium text-indigo-600 truncate">{{ holiday.name }}</p>
                    <p class="ml-1 flex-shrink-0 font-normal text-gray-500">
                      ({{ holiday.holidayType }})
                    </p>
                  </div>
                  <div class="mt-2 flex">
                    <div class="flex items-center text-sm text-gray-500">
                      <CalendarIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-gray-400" />
                      <p>
                        {{ formatDate(holiday.holidayDate) }}
                        <span v-if="holiday.isRecurring" class="ml-1">(循环)</span>
                      </p>
                    </div>
                  </div>
                  <div v-if="holiday.description" class="mt-2 text-sm text-gray-500">
                    <p>{{ holiday.description }}</p>
                  </div>
                </div>
              </div>
              <div class="ml-5 flex-shrink-0">
                <button
                  @click="() => editHoliday(holiday)"
                  class="text-indigo-600 hover:text-indigo-900 mr-3"
                >
                  编辑
                </button>
                <button
                  @click="deleteHoliday(holiday.id)"
                  class="text-red-600 hover:text-red-900"
                >
                  删除
                </button>
              </div>
            </div>
          </li>
        </ul>
      </div>

      <!-- 添加/编辑节日模态框 -->
      <div v-if="showModal" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 9999; display: flex; align-items: center; justify-content: center;">
        <div style="background: white; padding: 30px; border-radius: 12px; min-width: 400px; max-width: 90%; box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);">
          <h3 style="margin-bottom: 24px; font-size: 20px; font-weight: 600; color: #111827;">
            {{ isEditing ? '编辑节日' : '添加节日' }}
          </h3>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">节日名称</label>
            <input 
              v-model="currentHoliday.name" 
              type="text" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
              placeholder="请输入节日名称"
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">节日日期</label>
            <input 
              v-model="currentHoliday.holidayDate" 
              type="date" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">节日类型</label>
            <select 
              v-model="currentHoliday.holidayType" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;"
            >
              <option value="传统节日">传统节日</option>
              <option value="法定假日">法定假日</option>
              <option value="纪念日">纪念日</option>
              <option value="其他">其他</option>
            </select>
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">描述</label>
            <textarea 
              v-model="currentHoliday.description" 
              rows="3" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px; resize: vertical;" 
              placeholder="请输入节日描述（可选）"
            ></textarea>
          </div>
          
          <div style="margin-bottom: 24px;">
            <label style="display: flex; align-items: center; cursor: pointer;">
              <input 
                v-model="currentHoliday.isRecurring" 
                type="checkbox" 
                style="margin-right: 8px; width: 16px; height: 16px;" 
              />
              <span style="font-size: 14px; color: #374151;">是否循环节日</span>
            </label>
          </div>
          
          <div style="text-align: right;">
            <button 
              @click="closeModal" 
              style="margin-right: 12px; padding: 10px 20px; border: 1px solid #d1d5db; background: white; border-radius: 6px; font-size: 14px; font-weight: 500; color: #374151; cursor: pointer;"
            >
              取消
            </button>
            <button 
              @click="saveHoliday" 
              style="padding: 10px 20px; background: #4f46e5; color: white; border: none; border-radius: 6px; font-size: 14px; font-weight: 500; cursor: pointer;"
            >
              保存
            </button>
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

      <!-- 加载提示 -->
      <div v-if="loading" class="mt-4 flex justify-center">
        <div class="animate-spin rounded-full h-8 w-8 border-b-2 border-indigo-600"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { CalendarIcon, XCircleIcon, CheckCircleIcon } from '@heroicons/vue/24/outline'
import { holidayApi } from '../../services/apiService'

// 节日数据类型
interface Holiday {
  id: number
  name: string
  holidayDate: string
  holidayType: string
  description: string
  isRecurring: boolean
}

// 响应式数据
const holidays = ref<Holiday[]>([])
const showModal = ref(false)
const isEditing = ref(false)
const loading = ref(false)
const error = ref('')
const currentHoliday = ref<Holiday>({
  id: 0,
  name: '',
  holidayDate: '',
  holidayType: '传统节日',
  description: '',
  isRecurring: false
})

// 格式化日期
const formatDate = (dateString: string) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

// 打开创建模态框
const openCreateModal = () => {
  isEditing.value = false
  currentHoliday.value = {
    id: 0,
    name: '',
    holidayDate: '',
    holidayType: '传统节日',
    description: '',
    isRecurring: false
  }
  showModal.value = true
}

// 编辑节日
const editHoliday = (holiday: Holiday) => {
  isEditing.value = true
  currentHoliday.value = { ...holiday }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
  error.value = ''
}

// 获取所有节日
const fetchHolidays = async () => {
  loading.value = true
  error.value = ''
  
  try {
    const response = await holidayApi.getAllHolidays()
    holidays.value = response.data || []
  } catch (err) {
    error.value = '获取节日列表失败: ' + (err as Error).message
    console.error('获取节日列表失败:', err)
  } finally {
    loading.value = false
  }
}

// 保存节日
const saveHoliday = async () => {
  loading.value = true
  error.value = ''
  
  try {
    if (isEditing.value) {
      await holidayApi.updateHoliday(currentHoliday.value.id, currentHoliday.value)
    } else {
      await holidayApi.createHoliday(currentHoliday.value)
    }
    
    // 重新获取节日列表
    await fetchHolidays()
    closeModal()
  } catch (err: any) {
    console.error('保存节日时发生错误:', err);
    console.error('错误详情:', err.response);
    error.value = '保存节日失败: ' + (err.response?.data?.message || err.message || '未知错误')
  } finally {
    loading.value = false
  }
}

// 删除节日
const deleteHoliday = async (id: number) => {
  if (confirm('确定要删除这个节日吗？')) {
    loading.value = true
    error.value = ''
    
    try {
      await holidayApi.deleteHoliday(id)
      // 重新获取节日列表
      await fetchHolidays()
    } catch (err: any) {
      error.value = '删除节日失败: ' + (err.response?.data?.message || err.message || '未知错误')
      console.error('删除节日失败:', err)
    } finally {
      loading.value = false
    }
  }
}

// 组件挂载时获取节日数据
onMounted(() => {
  fetchHolidays()
})
</script>
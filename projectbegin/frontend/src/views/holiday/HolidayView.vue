<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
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
                  @click="editHoliday(holiday)"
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
      <div v-if="showModal" class="fixed z-10 inset-0 overflow-y-auto">
        <div class="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
          <div class="fixed inset-0 transition-opacity" aria-hidden="true">
            <div class="absolute inset-0 bg-gray-500 opacity-75"></div>
          </div>

          <span class="hidden sm:inline-block sm:align-middle sm:h-screen" aria-hidden="true">&#8203;</span>

          <div class="inline-block align-bottom bg-white rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-lg sm:w-full">
            <div class="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
              <div class="sm:flex sm:items-start">
                <div class="mt-3 text-center sm:mt-0 sm:ml-4 sm:text-left w-full">
                  <h3 class="text-lg leading-6 font-medium text-gray-900" id="modal-title">
                    {{ isEditing ? '编辑节日' : '添加节日' }}
                  </h3>
                  <div class="mt-2">
                    <form @submit.prevent="saveHoliday">
                      <div class="grid grid-cols-1 gap-y-6 gap-x-4 sm:grid-cols-6">
                        <div class="sm:col-span-6">
                          <label for="name" class="block text-sm font-medium text-gray-700">
                            节日名称
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentHoliday.name"
                              type="text"
                              name="name"
                              id="name"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-3">
                          <label for="holidayDate" class="block text-sm font-medium text-gray-700">
                            节日日期
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentHoliday.holidayDate"
                              type="date"
                              name="holidayDate"
                              id="holidayDate"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-3">
                          <label for="holidayType" class="block text-sm font-medium text-gray-700">
                            节日类型
                          </label>
                          <div class="mt-1">
                            <select
                              v-model="currentHoliday.holidayType"
                              id="holidayType"
                              name="holidayType"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            >
                              <option value="传统节日">传统节日</option>
                              <option value="法定假日">法定假日</option>
                              <option value="纪念日">纪念日</option>
                              <option value="其他">其他</option>
                            </select>
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="description" class="block text-sm font-medium text-gray-700">
                            描述
                          </label>
                          <div class="mt-1">
                            <textarea
                              v-model="currentHoliday.description"
                              id="description"
                              name="description"
                              rows="3"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            ></textarea>
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <div class="flex items-center">
                            <input
                              v-model="currentHoliday.isRecurring"
                              id="isRecurring"
                              name="isRecurring"
                              type="checkbox"
                              class="h-4 w-4 text-indigo-600 focus:ring-indigo-500 border-gray-300 rounded"
                            />
                            <label for="isRecurring" class="ml-2 block text-sm text-gray-900">
                              是否循环节日
                            </label>
                          </div>
                        </div>
                      </div>
                    </form>
                  </div>
                </div>
              </div>
            </div>
            <div class="bg-gray-50 px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
              <button
                @click="saveHoliday"
                type="button"
                class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:ml-3 sm:w-auto sm:text-sm"
              >
                保存
              </button>
              <button
                @click="closeModal"
                type="button"
                class="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm"
              >
                取消
              </button>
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

      <!-- 加载提示 -->
      <div v-if="loading" class="mt-4 flex justify-center">
        <div class="animate-spin rounded-full h-8 w-8 border-b-2 border-indigo-600"></div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { CalendarIcon, XCircleIcon } from '@heroicons/vue/24/outline'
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
    holidays.value = response.data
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
      // 编辑节日
      await holidayApi.updateHoliday(currentHoliday.value.id, currentHoliday.value)
    } else {
      // 创建节日
      await holidayApi.createHoliday(currentHoliday.value)
    }
    
    // 重新获取节日列表
    await fetchHolidays()
    closeModal()
  } catch (err) {
    error.value = '保存节日失败: ' + (err as Error).message
    console.error('保存节日失败:', err)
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
    } catch (err) {
      error.value = '删除节日失败: ' + (err as Error).message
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
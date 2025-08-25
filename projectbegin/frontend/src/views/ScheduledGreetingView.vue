<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">定时发送设置</h1>
        <button
          @click="saveScheduleSettings"
          class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
        >
          保存设置
        </button>
      </div>

      <!-- 设置说明 -->
      <div class="bg-blue-50 border border-blue-200 rounded-md p-4 mb-6">
        <div class="flex">
          <div class="flex-shrink-0">
            <InformationCircleIcon class="h-5 w-5 text-blue-400" />
          </div>
          <div class="ml-3">
            <h3 class="text-sm font-medium text-blue-800">功能说明</h3>
            <div class="mt-2 text-sm text-blue-700">
              <p>在此页面可以设置特定节日向指定好友自动发送问候邮件。系统会在每天上午9点检查当天的节日，并向配置的好友发送问候。</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 节日选择 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">选择节日</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">选择要设置定时发送的节日</p>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <div class="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
              <div
                v-for="holiday in holidays"
                :key="holiday.id"
                @click="selectHoliday(holiday)"
                :class="[
                  'relative rounded-lg border p-4 cursor-pointer hover:border-indigo-300',
                  selectedHoliday?.id === holiday.id ? 'border-indigo-500 bg-indigo-50' : 'border-gray-300'
                ]"
              >
                <div class="flex items-center">
                  <div class="flex-shrink-0">
                    <CalendarIcon class="h-6 w-6 text-gray-400" />
                  </div>
                  <div class="ml-3">
                    <h4 class="text-sm font-medium text-gray-900">{{ holiday.name }}</h4>
                    <p class="text-sm text-gray-500">{{ formatDate(holiday.holidayDate) }}</p>
                  </div>
                </div>
                <div v-if="selectedHoliday?.id === holiday.id" class="absolute top-2 right-2">
                  <CheckCircleIcon class="h-5 w-5 text-indigo-600" />
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 好友选择 -->
      <div v-if="selectedHoliday" class="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">选择好友</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">选择在 {{ selectedHoliday.name }} 时要发送问候的好友</p>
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
                        'h-8 w-8 rounded-full flex items-center justify-center transition-colors duration-200',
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
                
                <!-- 未选中时的悬停提示 -->
                <div 
                  v-else
                  class="absolute top-2 right-2 opacity-0 group-hover:opacity-100 transition-opacity duration-200"
                >
                  <div class="bg-gray-200 text-gray-600 rounded-full p-1">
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

      <!-- 问候模板选择 -->
      <div v-if="selectedHoliday" class="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
        <!-- 添加调试信息 -->
        <div class="px-4 py-2 bg-yellow-100 border border-yellow-400 rounded">
          <p>模板调试信息:</p>
          <p>模板总数: {{ templates.length }}</p>
          <p>当前筛选: {{ templateFilter || '全部' }}</p>
          <p>筛选后数量: {{ filteredTemplates.length }}</p>
          <p>模板分类: {{ templateCategories.join(', ') }}</p>
        </div>
        
        <div class="px-4 py-5 sm:px-6">
          <h3 class="text-lg leading-6 font-medium text-gray-900">选择问候模板</h3>
          <p class="mt-1 max-w-2xl text-sm text-gray-500">为 {{ selectedHoliday.name }} 选择问候模板</p>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <!-- 模板筛选 -->
            <div class="mb-4">
              <div class="flex flex-wrap gap-2">
                <button
                  @click="filterTemplates('')"
                  :class="[
                    'px-3 py-1 rounded-full text-sm font-medium transition-colors duration-200',
                    templateFilter === '' 
                      ? 'bg-indigo-600 text-white' 
                      : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
                  ]"
                >
                  全部
                </button>
                <button
                  v-for="category in templateCategories"
                  :key="category"
                  @click="filterTemplates(category)"
                  :class="[
                    'px-3 py-1 rounded-full text-sm font-medium transition-colors duration-200',
                    templateFilter === category 
                      ? 'bg-indigo-600 text-white' 
                      : 'bg-gray-200 text-gray-700 hover:bg-gray-300'
                  ]"
                >
                  {{ category }}
                </button>
              </div>
            </div>

            <!-- 模板列表 -->
            <div class="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:grid-cols-3">
              <div
                v-for="template in filteredTemplates"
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
                    <p class="text-xs text-gray-400 mt-1">使用次数: {{ template.usageCount || 0 }}</p>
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
                
                <!-- 模板标签 -->
                <div class="absolute bottom-2 right-2">
                  <span 
                    v-if="template.isPublic"
                    class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-green-100 text-green-800"
                  >
                    公开
                  </span>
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

      <!-- 已配置的定时任务 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-lg">
        <div class="px-4 py-5 sm:px-6">
          <div class="flex justify-between items-center">
            <div>
              <h3 class="text-lg leading-6 font-medium text-gray-900">已配置的定时任务</h3>
              <p class="mt-1 max-w-2xl text-sm text-gray-500">当前已设置的节日问候任务</p>
            </div>
            <div class="flex space-x-2">
              <button
                @click="exportSchedules"
                class="inline-flex items-center px-3 py-2 border border-gray-300 shadow-sm text-sm leading-4 font-medium rounded-md text-gray-700 bg-white hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
              >
                <DocumentArrowDownIcon class="h-4 w-4 mr-1" />
                导出
              </button>
              <button
                @click="clearAllSchedules"
                class="inline-flex items-center px-3 py-2 border border-red-300 shadow-sm text-sm leading-4 font-medium rounded-md text-red-700 bg-white hover:bg-red-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-red-500"
              >
                清空全部
              </button>
            </div>
          </div>
        </div>
        <div class="border-t border-gray-200">
          <div class="px-4 py-5 sm:p-6">
            <!-- 统计信息 -->
            <div v-if="scheduledGreetings.length > 0" class="mb-6 grid grid-cols-1 md:grid-cols-4 gap-4">
              <div class="bg-blue-50 p-4 rounded-lg">
                <div class="flex items-center">
                  <CalendarIcon class="h-8 w-8 text-blue-600" />
                  <div class="ml-3">
                    <p class="text-sm font-medium text-blue-600">总任务数</p>
                    <p class="text-2xl font-bold text-blue-900">{{ scheduledGreetings.length }}</p>
                  </div>
                </div>
              </div>
              <div class="bg-green-50 p-4 rounded-lg">
                <div class="flex items-center">
                  <UserGroupIcon class="h-8 w-8 text-green-600" />
                  <div class="ml-3">
                    <p class="text-sm font-medium text-green-600">总好友数</p>
                    <p class="text-2xl font-bold text-green-900">{{ totalFriends }}</p>
                  </div>
                </div>
              </div>
              <div class="bg-purple-50 p-4 rounded-lg">
                <div class="flex items-center">
                  <DocumentTextIcon class="h-8 w-8 text-purple-600" />
                  <div class="ml-3">
                    <p class="text-sm font-medium text-purple-600">使用模板数</p>
                    <p class="text-2xl font-bold text-purple-900">{{ uniqueTemplates }}</p>
                  </div>
                </div>
              </div>
              <div class="bg-yellow-50 p-4 rounded-lg">
                <div class="flex items-center">
                  <ClockIcon class="h-8 w-8 text-yellow-600" />
                  <div class="ml-3">
                    <p class="text-sm font-medium text-yellow-600">下次执行</p>
                    <p class="text-sm font-bold text-yellow-900">{{ nextExecutionDate }}</p>
                  </div>
                </div>
              </div>
            </div>

            <!-- 任务列表 -->
            <div v-if="scheduledGreetings.length === 0" class="text-center py-8">
              <CalendarIcon class="mx-auto h-12 w-12 text-gray-400" />
              <h3 class="mt-2 text-sm font-medium text-gray-900">暂无定时任务</h3>
              <p class="mt-1 text-sm text-gray-500">选择节日、好友和模板来创建定时问候任务</p>
            </div>
            
            <div v-else class="space-y-4">
              <div
                v-for="schedule in scheduledGreetings"
                :key="schedule.id"
                class="bg-gray-50 rounded-lg p-4 border border-gray-200"
              >
                <div class="flex items-start justify-between">
                  <div class="flex-1">
                    <div class="flex items-center mb-2">
                      <CalendarIcon class="h-5 w-5 text-indigo-600 mr-2" />
                      <h4 class="text-lg font-medium text-gray-900">{{ schedule.holidayName }}</h4>
                      <span class="ml-2 inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-indigo-100 text-indigo-800">
                        {{ schedule.friendCount }} 位好友
                      </span>
                    </div>
                    
                    <div class="grid grid-cols-1 md:grid-cols-2 gap-4 mb-3">
                      <div>
                        <p class="text-sm text-gray-600">使用模板:</p>
                        <p class="text-sm font-medium text-gray-900">{{ schedule.templateName }}</p>
                      </div>
                      <div>
                        <p class="text-sm text-gray-600">创建时间:</p>
                        <p class="text-sm font-medium text-gray-900">{{ formatDate(schedule.createdAt) }}</p>
                      </div>
                    </div>
                    
                    <!-- 好友列表 -->
                    <div v-if="schedule.friends && schedule.friends.length > 0">
                      <p class="text-sm text-gray-600 mb-2">发送对象:</p>
                      <div class="flex flex-wrap gap-2">
                        <span
                          v-for="friend in schedule.friends"
                          :key="friend.id"
                          class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium bg-blue-100 text-blue-800"
                        >
                          {{ friend.nickname }}
                        </span>
                      </div>
                    </div>
                  </div>
                  
                  <div class="flex flex-col space-y-2 ml-4">
                    <button
                      @click="editSchedule(schedule)"
                      class="inline-flex items-center px-3 py-1 border border-gray-300 shadow-sm text-xs font-medium rounded text-gray-700 bg-white hover:bg-gray-50"
                    >
                      <PencilIcon class="h-3 w-3 mr-1" />
                      编辑
                    </button>
                    <button
                      @click="previewSchedule(schedule)"
                      class="inline-flex items-center px-3 py-1 border border-blue-300 shadow-sm text-xs font-medium rounded text-blue-700 bg-white hover:bg-blue-50"
                    >
                      <EyeIcon class="h-3 w-3 mr-1" />
                      预览
                    </button>
                    <button
                      @click="toggleScheduleStatus(schedule)"
                      :class="[
                        'inline-flex items-center px-3 py-1 border shadow-sm text-xs font-medium rounded',
                        schedule.isActive 
                          ? 'border-green-300 text-green-700 bg-white hover:bg-green-50' 
                          : 'border-gray-300 text-gray-700 bg-white hover:bg-gray-50'
                      ]"
                    >
                      <CheckCircleIcon v-if="schedule.isActive" class="h-3 w-3 mr-1" />
                      <XCircleIcon v-else class="h-3 w-3 mr-1" />
                      {{ schedule.isActive ? '启用' : '禁用' }}
                    </button>
                    <button
                      @click="removeSchedule(schedule.id)"
                      class="inline-flex items-center px-3 py-1 border border-red-300 shadow-sm text-xs font-medium rounded text-red-700 bg-white hover:bg-red-50"
                    >
                      <TrashIcon class="h-3 w-3 mr-1" />
                      删除
                    </button>
                  </div>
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
import { ref, onMounted, computed } from 'vue'
import { 
  CalendarIcon, 
  DocumentTextIcon, 
  CheckCircleIcon, 
  XCircleIcon, 
  InformationCircleIcon,
  DocumentArrowDownIcon,
  UserGroupIcon,
  ClockIcon,
  PencilIcon,
  EyeIcon,
  TrashIcon
} from '@heroicons/vue/24/outline'
import { holidayApi, friendApi, templateApi } from '@/services/apiService'

// 数据类型定义
interface Holiday {
  id: number
  name: string
  holidayDate: string
  holidayType: string
  description: string
  isRecurring: boolean
}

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

interface ScheduledGreeting {
  id: number
  holidayName: string
  templateName: string
  friendCount: number
  isActive: boolean
  createdAt: string
  friends: Friend[]
}

// 响应式数据
const holidays = ref<Holiday[]>([])
const friends = ref<Friend[]>([])
const templates = ref<Template[]>([])
const selectedHoliday = ref<Holiday | null>(null)
const selectedFriends = ref<Friend[]>([])
const selectedTemplate = ref<Template | null>(null)
const scheduledGreetings = ref<ScheduledGreeting[]>([])
const loading = ref(false)
const error = ref('')
const success = ref('')
const templateFilter = ref('')

// 计算属性：模板分类
const templateCategories = computed(() => {
  const categories = [...new Set(templates.value.map(t => t.category))].sort()
  return categories.filter(c => c) // 移除空值
})

// 计算属性：过滤后的模板
const filteredTemplates = computed(() => {
  if (templateFilter.value === '' || templateFilter.value === '全部') {
    return templates.value
  }
  return templates.value.filter(template => template.category === templateFilter.value)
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

// 获取姓名首字母
const getInitials = (name: string) => {
  return name.charAt(0).toUpperCase()
}

// 选择节日
const selectHoliday = (holiday: Holiday) => {
  selectedHoliday.value = holiday
  selectedFriends.value = []
  selectedTemplate.value = null
  
  // 获取与该节日相关的模板
  fetchTemplatesByHoliday(holiday.id)
}

// 切换好友选择
const toggleFriendSelection = (friend: Friend) => {
  console.log('toggleFriendSelection 被调用，好友:', friend);
  console.log('当前选中的好友:', selectedFriends.value);
  
  const index = selectedFriends.value.findIndex(f => f.id === friend.id)
  console.log('找到的索引:', index);
  
  if (index > -1) {
    selectedFriends.value.splice(index, 1)
    console.log('移除好友后:', selectedFriends.value);
  } else {
    selectedFriends.value.push(friend)
    console.log('添加好友后:', selectedFriends.value);
  }
}

// 选择模板
const selectTemplate = (template: Template) => {
  selectedTemplate.value = template
}

// 过滤模板
const filterTemplates = (category: string) => {
  templateFilter.value = category
}

// 获取所有节日
const fetchHolidays = async () => {
  loading.value = true
  error.value = ''
  
  try {
    const response = await holidayApi.getAllHolidays()
    holidays.value = response.data || []
  } catch (err: any) {
    error.value = '获取节日列表失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取节日列表失败:', err)
  } finally {
    loading.value = false
  }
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

// 根据节日获取模板
const fetchTemplatesByHoliday = async (holidayId: number) => {
  loading.value = true
  error.value = ''
  
  try {
    console.log('正在获取节日模板，节日ID:', holidayId)
    const response = await templateApi.getTemplatesByHoliday(holidayId)
    console.log('模板API响应:', response)
    templates.value = response.data || []
    console.log('设置模板数据:', templates.value)
    
    // 如果没有找到特定节日的模板，获取所有模板作为备选
    if (templates.value.length === 0) {
      console.log('没有找到节日特定模板，获取所有模板')
      const allTemplatesResponse = await templateApi.getAllTemplates()
      templates.value = allTemplatesResponse.data || []
      console.log('设置所有模板数据:', templates.value)
    }
  } catch (err: any) {
    console.error('获取节日模板失败:', err)
    error.value = '获取节日模板失败: ' + (err.response?.data?.message || err.message || '未知错误')
    // 如果获取失败，尝试获取所有模板
    try {
      console.log('尝试获取所有模板作为备选')
      const allTemplatesResponse = await templateApi.getAllTemplates()
      templates.value = allTemplatesResponse.data || []
      console.log('设置所有模板数据:', templates.value)
    } catch (fallbackErr: any) {
      console.error('获取所有模板也失败:', fallbackErr)
    }
  } finally {
    loading.value = false
  }
}

// 保存定时发送设置
const saveScheduleSettings = async () => {
  if (!selectedHoliday.value || selectedFriends.value.length === 0 || !selectedTemplate.value) {
    error.value = '请选择节日、至少一位好友和一个模板'
    return
  }
  
  loading.value = true
  error.value = ''
  success.value = ''
  
  try {
    const schedule = {
      holidayId: selectedHoliday.value.id,
      holidayName: selectedHoliday.value.name,
      friendIds: selectedFriends.value.map(f => f.id),
      friends: selectedFriends.value, // 保存完整的好友信息
      templateId: selectedTemplate.value.id,
      templateName: selectedTemplate.value.name,
      friendCount: selectedFriends.value.length,
      isActive: true,
      createdAt: new Date().toISOString()
    }
    
    const savedSchedules = JSON.parse(localStorage.getItem('scheduledGreetings') || '[]')
    savedSchedules.push(schedule)
    localStorage.setItem('scheduledGreetings', JSON.stringify(savedSchedules))
    
    success.value = '定时发送设置已保存'
    loadScheduledGreetings()
    
    // 清空选择
    selectedHoliday.value = null
    selectedFriends.value = []
    selectedTemplate.value = null
    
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

// 加载已配置的定时任务
const loadScheduledGreetings = () => {
  try {
    const savedSchedules = JSON.parse(localStorage.getItem('scheduledGreetings') || '[]')
    scheduledGreetings.value = savedSchedules.map((schedule: any) => ({
      id: schedule.holidayId,
      holidayName: schedule.holidayName,
      templateName: schedule.templateName,
      friendCount: schedule.friendCount,
      isActive: true, // 假设所有加载的都启用
      createdAt: new Date().toISOString(), // 模拟创建时间
      friends: schedule.friendIds.map((friendId: number) => 
        friends.value.find(f => f.id === friendId) || { id: friendId, nickname: '未知好友', email: '未知邮箱' }
      )
    }))
  } catch (e) {
    console.error('加载定时任务失败:', e)
  }
}

// 删除定时任务
const removeSchedule = (id: number) => {
  try {
    const savedSchedules = JSON.parse(localStorage.getItem('scheduledGreetings') || '[]')
    const updatedSchedules = savedSchedules.filter((schedule: any) => schedule.holidayId !== id)
    localStorage.setItem('scheduledGreetings', JSON.stringify(updatedSchedules))
    loadScheduledGreetings()
    success.value = '定时任务已删除'
    
    // 3秒后清除成功消息
    setTimeout(() => {
      success.value = ''
    }, 3000)
  } catch (err: any) {
    error.value = '删除定时任务失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('删除定时任务失败:', err)
  }
}

// 导出定时任务
const exportSchedules = () => {
  const data = scheduledGreetings.value.map(schedule => ({
    "节日": schedule.holidayName,
    "模板": schedule.templateName,
    "好友数量": schedule.friendCount,
    "创建时间": formatDate(schedule.createdAt),
    "发送对象": schedule.friends.map(f => f.nickname).join(', ')
  }));

  const blob = new Blob([JSON.stringify(data, null, 2)], { type: 'application/json' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = 'scheduled_greetings.json';
  document.body.appendChild(a);
  a.click();
  document.body.removeChild(a);
  URL.revokeObjectURL(url);
  success.value = '定时任务已导出为 scheduled_greetings.json';
  setTimeout(() => {
    success.value = '';
  }, 3000);
};

// 清空全部定时任务
const clearAllSchedules = () => {
  if (confirm('确定要清空所有定时任务吗？这将删除所有已配置的节日问候任务。')) {
    localStorage.removeItem('scheduledGreetings');
    loadScheduledGreetings();
    success.value = '所有定时任务已清空';
    setTimeout(() => {
      success.value = '';
    }, 3000);
  }
};

// 编辑定时任务
const editSchedule = (schedule: ScheduledGreeting) => {
  // 找到对应的节日、好友和模板
  const holiday = holidays.value.find(h => h.name === schedule.holidayName)
  if (holiday) {
    selectHoliday(holiday)
  }
  
  // 设置选中的好友
  if (schedule.friends) {
    selectedFriends.value = schedule.friends
  }
  
  // 设置选中的模板
  const template = templates.value.find(t => t.name === schedule.templateName)
  if (template) {
    selectedTemplate.value = template
  }
  
  // 滚动到顶部
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// 预览定时任务
const previewSchedule = (schedule: ScheduledGreeting) => {
  // 在实际应用中，这里会打开一个模态框或新页面显示预览
  alert(`预览定时任务: ${schedule.holidayName} - ${schedule.templateName} (好友: ${schedule.friends.map(f => f.nickname).join(', ')})`);
};

// 切换定时任务状态
const toggleScheduleStatus = (schedule: ScheduledGreeting) => {
  schedule.isActive = !schedule.isActive;
  // 在实际应用中，这里会调用API更新状态
  console.log('切换定时任务状态:', schedule);
};

// 计算属性：总好友数
const totalFriends = computed(() => {
  return scheduledGreetings.value.reduce((sum, schedule) => sum + schedule.friendCount, 0);
});

// 计算属性：使用模板数
const uniqueTemplates = computed(() => {
  const templateNames = new Set(scheduledGreetings.value.map(s => s.templateName));
  return templateNames.size;
});

// 计算属性：下次执行日期
const nextExecutionDate = computed(() => {
  const now = new Date();
  const currentYear = now.getFullYear();
  
  // 找到最近的节日
  const upcomingHolidays = holidays.value
    .filter(holiday => {
      const holidayDate = new Date(holiday.holidayDate);
      holidayDate.setFullYear(currentYear);
      return holidayDate > now;
    })
    .sort((a, b) => new Date(a.holidayDate).getTime() - new Date(b.holidayDate).getTime());
  
  if (upcomingHolidays.length > 0) {
    return formatDate(upcomingHolidays[0].holidayDate);
  }
  
  return '暂无';
});


// 组件挂载时获取数据
onMounted(() => {
  fetchHolidays()
  fetchFriends()
  fetchTemplates()
  loadScheduledGreetings()
})
</script>
<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">问候模板</h1>
        <div class="flex space-x-3">
          <button
            @click="openBuiltInModal"
            class="bg-green-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500"
          >
            选择内置模板
          </button>
          <button
            @click="openCreateModal"
            class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
          >
            创建模板
          </button>
        </div>
      </div>

      <!-- 模板分类筛选 -->
      <div class="mb-6">
        <div class="flex flex-wrap gap-2">
          <button
            @click="selectedCategory = ''"
            :class="[
              'px-3 py-1 rounded-full text-sm font-medium',
              selectedCategory === '' ? 'bg-indigo-100 text-indigo-800' : 'bg-gray-100 text-gray-800 hover:bg-gray-200'
            ]"
          >
            全部
          </button>
          <button
            v-for="category in categories"
            :key="category"
            @click="selectedCategory = category"
            :class="[
              'px-3 py-1 rounded-full text-sm font-medium',
              selectedCategory === category ? 'bg-indigo-100 text-indigo-800' : 'bg-gray-100 text-gray-800 hover:bg-gray-200'
            ]"
          >
            {{ category }}
          </button>
        </div>
      </div>

      <!-- 模板列表 -->
      <div class="grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-3">
        <div
          v-for="template in filteredTemplates"
          :key="template.id"
          class="bg-white overflow-hidden shadow rounded-lg divide-y divide-gray-200"
        >
          <div class="px-4 py-5 sm:px-6">
            <div class="flex justify-between items-start">
              <h3 class="text-lg font-medium text-gray-900">{{ template.name }}</h3>
              <div class="flex space-x-2">
                <button
                  @click="toggleFavorite(template)"
                  class="text-gray-400 hover:text-yellow-500"
                >
                  <StarIcon v-if="template.isFavorite" class="h-5 w-5 text-yellow-400" />
                  <StarIcon v-else class="h-5 w-5" />
                </button>
                <button
                  @click="editTemplate(template)"
                  class="text-gray-400 hover:text-indigo-500"
                >
                  <PencilIcon class="h-5 w-5" />
                </button>
              </div>
            </div>
            <p class="mt-1 text-sm text-gray-500">{{ template.category }}</p>
          </div>
          <div class="px-4 py-5 sm:px-6">
            <div class="text-sm text-gray-700 whitespace-pre-wrap">
              {{ truncateContent(template.content, 100) }}
            </div>
          </div>
          <div class="px-4 py-4 sm:px-6 bg-gray-50">
            <div class="flex justify-between items-center">
              <div class="flex items-center text-sm text-gray-500">
                <UserIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-gray-400" />
                <span>{{ template.usageCount }} 次使用</span>
              </div>
              <button
                @click="useTemplate(template)"
                class="inline-flex items-center px-3 py-1 border border-transparent text-sm font-medium rounded-md text-indigo-700 bg-indigo-100 hover:bg-indigo-200 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
              >
                使用
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- 内置模板选择模态框 -->
      <div v-if="showBuiltInModal" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 9999; display: flex; align-items: center; justify-content: center;">
        <div style="background: white; padding: 30px; border-radius: 12px; min-width: 600px; max-width: 90%; max-height: 80%; overflow-y: auto;">
          <h3 style="margin-bottom: 24px; font-size: 20px; font-weight: 600; color: #111827;">选择内置模板</h3>
          
          <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 16px;">
            <div
              v-for="template in builtInTemplates"
              :key="template.name"
              @click="selectBuiltInTemplate(template)"
              style="border: 1px solid #d1d5db; border-radius: 8px; padding: 16px; cursor: pointer; transition: all 0.2s;"
              class="hover:border-indigo-300 hover:bg-gray-50"
            >
              <h4 style="font-size: 16px; font-weight: 600; color: #111827; margin-bottom: 8px;">{{ template.name }}</h4>
              <p style="font-size: 12px; color: #6b7280; margin-bottom: 8px;">{{ template.category }} - {{ styleTypes.find(s => s.value === template.styleType)?.label }}</p>
              <p style="font-size: 14px; color: #374151; line-height: 1.5; max-height: 80px; overflow: hidden;">{{ template.content.substring(0, 100) }}...</p>
            </div>
          </div>
          
          <div style="text-align: right; margin-top: 24px;">
            <button 
              @click="closeBuiltInModal" 
              style="padding: 10px 20px; border: 1px solid #d1d5db; background: white; border-radius: 6px; font-size: 14px; font-weight: 500; color: #374151; cursor: pointer;"
            >
              取消
            </button>
          </div>
        </div>
      </div>

      <!-- 添加/编辑模板模态框 -->
      <div v-if="showModal" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 9999; display: flex; align-items: center; justify-content: center;">
        <div style="background: white; padding: 30px; border-radius: 12px; min-width: 500px; max-width: 90%; max-height: 80%; overflow-y: auto;">
          <h3 style="margin-bottom: 24px; font-size: 20px; font-weight: 600; color: #111827;">
            {{ isEditing ? '编辑模板' : '创建模板' }}
          </h3>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">模板名称 *</label>
            <input 
              v-model="currentTemplate.name" 
              type="text" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
              placeholder="请输入模板名称"
              required
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">分类</label>
            <select 
              v-model="currentTemplate.category" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;"
            >
              <option value="">请选择分类</option>
              <option v-for="category in categoryOptions" :key="category" :value="category">
                {{ category }}
              </option>
            </select>
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">样式类型</label>
            <select 
              v-model="currentTemplate.styleType" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;"
            >
              <option v-for="style in styleTypes" :key="style.value" :value="style.value">
                {{ style.label }}
              </option>
            </select>
          </div>
          
          <div style="margin-bottom: 24px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">模板内容 *</label>
            <textarea 
              v-model="currentTemplate.content" 
              rows="8" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px; resize: vertical;" 
              placeholder="请输入模板内容，可以使用 {name} 作为好友姓名的占位符"
              required
            ></textarea>
          </div>
          
          <div style="text-align: right;">
            <button 
              @click="closeModal" 
              style="margin-right: 12px; padding: 10px 20px; border: 1px solid #d1d5db; background: white; border-radius: 6px; font-size: 14px; font-weight: 500; color: #374151; cursor: pointer;"
            >
              取消
            </button>
            <button 
              @click="saveTemplate" 
              style="padding: 10px 20px; background: #4f46e5; color: white; border: none; border-radius: 6px; font-size: 14px; font-weight: 500; cursor: pointer;"
            >
              保存
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { StarIcon, PencilIcon, UserIcon } from '@heroicons/vue/24/outline'
import { templateApi } from '@/services/apiService'

// 模板数据类型
interface GreetingTemplate {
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
  isFavorite?: boolean
}

// 内置样式模板
const builtInTemplates = [
  {
    name: '春节问候模板',
    content: '亲爱的{name}，\n\n在这辞旧迎新的美好时刻，祝您新年快乐，身体健康，工作顺利，万事如意！\n\n祝您在新的一年里，心想事成，阖家幸福！',
    category: '节日祝福',
    styleType: 'formal'
  },
  {
    name: '生日祝福模板',
    content: '亲爱的{name}，\n\n祝你生日快乐！愿你的每一天都充满阳光和欢笑，愿你的每个愿望都能实现！\n\n祝你拥有一个美好的一年！',
    category: '生日祝福',
    styleType: 'casual'
  },
  {
    name: '中秋节问候模板',
    content: '亲爱的{name}，\n\n中秋佳节到来之际，送上我最真挚的祝福。愿你人圆月圆事事圆满，花好月好天天美好！\n\n千里共婵娟，祝你中秋快乐！',
    category: '节日祝福',
    styleType: 'poetic'
  },
  {
    name: '端午节问候模板',
    content: '亲爱的{name}，\n\n端午佳节，粽香四溢。愿你在这个传统节日里，身体健康，心情愉快，阖家欢乐！\n\n祝端午节快乐！',
    category: '节日祝福',
    styleType: 'traditional'
  },
  {
    name: '新年祝福模板',
    content: '亲爱的{name}，\n\n新的一年即将到来，愿你在新的一年里：\n事业蒸蒸日上，生活美满幸福，身体健康平安！\n\n新年快乐！',
    category: '节日祝福',
    styleType: 'formal'
  },
  {
    name: '感谢模板',
    content: '亲爱的{name}，\n\n感谢你一直以来的关心和支持。你的友谊是我最珍贵的财富。\n\n愿我们的友谊长存！',
    category: '感谢祝福',
    styleType: 'sincere'
  }
]

// 样式类型选项
const styleTypes = [
  { value: 'formal', label: '正式' },
  { value: 'casual', label: '轻松' },
  { value: 'poetic', label: '诗意' },
  { value: 'traditional', label: '传统' },
  { value: 'sincere', label: '真诚' },
  { value: 'humorous', label: '幽默' }
]

// 分类选项
const categoryOptions = [
  '节日祝福',
  '生日祝福',
  '感谢祝福',
  '问候祝福',
  '其他'
]

// 响应式数据
const templates = ref<GreetingTemplate[]>([])
const categories = ref<string[]>([])
const selectedCategory = ref('')
const showModal = ref(false)
const showBuiltInModal = ref(false)
const isEditing = ref(false)
const loading = ref(false)
const error = ref('')
const currentTemplate = ref<GreetingTemplate>({
  id: 0,
  name: '',
  content: '',
  styleType: 'formal',
  category: '',
  holidayId: null,
  isActive: true,
  language: 'zh-CN',
  isPublic: true,
  usageCount: 0,
  createdBy: 1
})

// 计算属性：过滤后的模板
const filteredTemplates = computed(() => {
  if (!selectedCategory.value) {
    return templates.value
  }
  return templates.value.filter(template => template.category === selectedCategory.value)
})

// 截断内容
const truncateContent = (content: string, maxLength: number) => {
  if (content.length <= maxLength) {
    return content
  }
  return content.substring(0, maxLength) + '...'
}

// 打开创建模态框
const openCreateModal = () => {
  isEditing.value = false
  currentTemplate.value = {
    id: 0,
    name: '',
    content: '',
    styleType: 'formal',
    category: '',
    holidayId: null,
    isActive: true,
    language: 'zh-CN',
    isPublic: true,
    usageCount: 0,
    createdBy: 1
  }
  showModal.value = true
}

// 打开内置模板选择模态框
const openBuiltInModal = () => {
  showBuiltInModal.value = true
}

// 选择内置模板
const selectBuiltInTemplate = (template: any) => {
  currentTemplate.value = {
    ...currentTemplate.value,
    name: template.name,
    content: template.content,
    category: template.category,
    styleType: template.styleType
  }
  showBuiltInModal.value = false
  showModal.value = true
}

// 编辑模板
const editTemplate = (template: GreetingTemplate) => {
  isEditing.value = true
  currentTemplate.value = { ...template }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 关闭内置模板模态框
const closeBuiltInModal = () => {
  showBuiltInModal.value = false
}

// 保存模板
const saveTemplate = async () => {
  loading.value = true
  error.value = ''
  
  try {
    if (isEditing.value) {
      await templateApi.updateTemplate(currentTemplate.value.id, currentTemplate.value)
    } else {
      await templateApi.createTemplate(currentTemplate.value)
    }
    
    // 重新获取模板列表
    await fetchTemplates()
    closeModal()
  } catch (err: any) {
    error.value = '保存模板失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('保存模板失败:', err)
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
    updateCategories()
  } catch (err: any) {
    error.value = '获取模板列表失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取模板列表失败:', err)
  } finally {
    loading.value = false
  }
}

// 使用模板（预览功能）
const useTemplate = (template: GreetingTemplate) => {
  // 显示模板预览
  alert(`模板预览: ${template.name}\n\n${template.content}`)
}

// 切换收藏状态
const toggleFavorite = (template: GreetingTemplate) => {
  template.isFavorite = !template.isFavorite
}

// 更新分类列表
const updateCategories = () => {
  const uniqueCategories = Array.from(
    new Set(templates.value.map(template => template.category).filter(Boolean))
  )
  categories.value = uniqueCategories
}

// 组件挂载时获取数据
onMounted(() => {
  fetchTemplates()
})
</script>
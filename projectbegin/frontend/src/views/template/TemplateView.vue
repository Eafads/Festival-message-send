<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">问候模板</h1>
        <button
          @click="openCreateModal"
          class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
        >
          创建模板
        </button>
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

      <!-- 添加/编辑模板模态框 -->
      <div v-if="showModal" class="fixed z-10 inset-0 overflow-y-auto">
        <div class="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
          <div class="fixed inset-0 transition-opacity" aria-hidden="true">
            <div class="absolute inset-0 bg-gray-500 opacity-75"></div>
          </div>

          <span class="hidden sm:inline-block sm:align-middle sm:h-screen" aria-hidden="true">&#8203;</span>

          <div class="inline-block align-bottom bg-white rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-2xl sm:w-full">
            <div class="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
              <div class="sm:flex sm:items-start">
                <div class="mt-3 text-center sm:mt-0 sm:ml-4 sm:text-left w-full">
                  <h3 class="text-lg leading-6 font-medium text-gray-900" id="modal-title">
                    {{ isEditing ? '编辑模板' : '创建模板' }}
                  </h3>
                  <div class="mt-2">
                    <form @submit.prevent="saveTemplate">
                      <div class="grid grid-cols-1 gap-y-6 gap-x-4 sm:grid-cols-6">
                        <div class="sm:col-span-6">
                          <label for="name" class="block text-sm font-medium text-gray-700">
                            模板名称 *
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentTemplate.name"
                              type="text"
                              name="name"
                              id="name"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-3">
                          <label for="category" class="block text-sm font-medium text-gray-700">
                            分类
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentTemplate.category"
                              type="text"
                              name="category"
                              id="category"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                              placeholder="例如：节日祝福、生日祝福等"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-3">
                          <label for="styleType" class="block text-sm font-medium text-gray-700">
                            样式类型
                          </label>
                          <div class="mt-1">
                            <select
                              v-model="currentTemplate.styleType"
                              id="styleType"
                              name="styleType"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            >
                              <option value="">选择样式</option>
                              <option value="formal">正式</option>
                              <option value="casual">随意</option>
                              <option value="humorous">幽默</option>
                              <option value="poetic">诗意</option>
                            </select>
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="content" class="block text-sm font-medium text-gray-700">
                            模板内容 *
                          </label>
                          <div class="mt-1">
                            <textarea
                              v-model="currentTemplate.content"
                              id="content"
                              name="content"
                              rows="6"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                              placeholder="请输入问候模板内容，可以使用 {name} 作为占位符"
                            ></textarea>
                          </div>
                          <p class="mt-2 text-sm text-gray-500">
                            提示：使用 {name} 作为收件人姓名的占位符
                          </p>
                        </div>

                        <div class="sm:col-span-6">
                          <div class="flex items-center">
                            <input
                              v-model="currentTemplate.isPublic"
                              id="isPublic"
                              name="isPublic"
                              type="checkbox"
                              class="h-4 w-4 text-indigo-600 focus:ring-indigo-500 border-gray-300 rounded"
                            />
                            <label for="isPublic" class="ml-2 block text-sm text-gray-900">
                              设为公开模板（其他用户可见）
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
                @click="saveTemplate"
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
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { StarIcon, PencilIcon, UserIcon } from '@heroicons/vue/24/outline'

// 模板数据类型
interface GreetingTemplate {
  id: number
  name: string
  content: string
  category: string
  styleType: string
  isPublic: boolean
  isFavorite: boolean
  usageCount: number
}

// 响应式数据
const templates = ref<GreetingTemplate[]>([])
const categories = ref<string[]>([])
const selectedCategory = ref('')
const showModal = ref(false)
const isEditing = ref(false)
const currentTemplate = ref<GreetingTemplate>({
  id: 0,
  name: '',
  content: '',
  category: '',
  styleType: '',
  isPublic: false,
  isFavorite: false,
  usageCount: 0
})

// 计算属性：过滤后的模板列表
const filteredTemplates = computed(() => {
  let result = templates.value
  
  // 根据分类筛选
  if (selectedCategory.value) {
    result = result.filter(template => template.category === selectedCategory.value)
  }
  
  return result
})

// 截断内容显示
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
    category: '',
    styleType: '',
    isPublic: false,
    isFavorite: false,
    usageCount: 0
  }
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

// 保存模板
const saveTemplate = () => {
  if (isEditing.value) {
    // 编辑模板逻辑
    const index = templates.value.findIndex(t => t.id === currentTemplate.value.id)
    if (index !== -1) {
      templates.value[index] = { ...currentTemplate.value }
    }
  } else {
    // 添加模板逻辑
    const newTemplate = {
      ...currentTemplate.value,
      id: templates.value.length + 1
    }
    templates.value.push(newTemplate)
  }
  
  // 更新分类列表
  updateCategories()
  closeModal()
}

// 使用模板
const useTemplate = (template: GreetingTemplate) => {
  // 增加使用次数
  const index = templates.value.findIndex(t => t.id === template.id)
  if (index !== -1) {
    templates.value[index].usageCount += 1
  }
  
  // 在实际应用中，这里可能会跳转到发送页面并预填充模板内容
  alert(`已选择模板: ${template.name}`)
}

// 切换收藏状态
const toggleFavorite = (template: GreetingTemplate) => {
  const index = templates.value.findIndex(t => t.id === template.id)
  if (index !== -1) {
    templates.value[index].isFavorite = !templates.value[index].isFavorite
  }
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
  // 模拟从API获取模板数据
  templates.value = [
    {
      id: 1,
      name: '春节问候模板',
      content: '亲爱的{name}，\n\n在这辞旧迎新的美好时刻，祝您新年快乐，身体健康，工作顺利，万事如意！\n\n祝您在新的一年里，心想事成，阖家幸福！',
      category: '节日祝福',
      styleType: 'formal',
      isPublic: true,
      isFavorite: true,
      usageCount: 128
    },
    {
      id: 2,
      name: '生日祝福模板',
      content: '亲爱的{name}，\n\n祝你生日快乐！愿你的每一天都充满阳光和欢笑，愿你的每个愿望都能实现！\n\n祝你拥有一个美好的一年！',
      category: '生日祝福',
      styleType: 'casual',
      isPublic: true,
      isFavorite: false,
      usageCount: 42
    },
    {
      id: 3,
      name: '中秋节问候模板',
      content: '亲爱的{name}，\n\n中秋佳节到来之际，送上我最真挚的祝福。愿你人圆月圆事事圆满，花好月好天天美好！\n\n千里共婵娟，祝你中秋快乐！',
      category: '节日祝福',
      styleType: 'poetic',
      isPublic: true,
      isFavorite: true,
      usageCount: 86
    }
  ]
  
  // 更新分类列表
  updateCategories()
})
</script>
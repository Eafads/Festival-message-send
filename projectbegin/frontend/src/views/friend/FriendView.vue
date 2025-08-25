<template>
  <div class="max-w-7xl mx-auto py-6 sm:px-6 lg:px-8">
    <div class="px-4 py-6 sm:px-0">
      <div class="flex justify-between items-center mb-6">
        <h1 class="text-2xl font-bold text-gray-900">好友管理</h1>
        <button
          @click="openCreateModal"
          class="bg-indigo-600 text-white px-4 py-2 rounded-md text-sm font-medium hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
        >
          添加好友
        </button>
      </div>

      <!-- 搜索和筛选 -->
      <div class="mb-6">
        <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between">
          <div class="flex-1 min-w-0">
            <div class="relative rounded-md shadow-sm">
              <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                <MagnifyingGlassIcon class="h-5 w-5 text-gray-400" />
              </div>
              <input
                v-model="searchKeyword"
                type="text"
                class="focus:ring-indigo-500 focus:border-indigo-500 block w-full pl-10 sm:text-sm border-gray-300 rounded-md"
                placeholder="搜索好友..."
              />
            </div>
          </div>
          <div class="mt-3 sm:mt-0 sm:ml-4">
            <button
              @click="toggleFavoriteFilter"
              :class="[
                'inline-flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-md',
                showFavoritesOnly ? 'bg-indigo-100 text-indigo-700' : 'bg-white text-gray-700 hover:bg-gray-50'
              ]"
            >
              <StarIcon class="h-5 w-5 mr-1" :class="showFavoritesOnly ? 'text-yellow-400' : 'text-gray-400'" />
              收藏
            </button>
          </div>
        </div>
      </div>

      <!-- 好友列表 -->
      <div class="bg-white shadow overflow-hidden sm:rounded-md">
        <ul class="divide-y divide-gray-200">
          <li v-for="friend in filteredFriends" :key="friend.id">
            <div class="px-4 py-4 flex items-center sm:px-6">
              <div class="min-w-0 flex-1 flex items-center">
                <div class="flex-shrink-0">
                  <div class="h-12 w-12 rounded-full bg-gray-300 flex items-center justify-center">
                    <span class="text-lg font-medium text-gray-700">{{ getInitials(friend.nickname) }}</span>
                  </div>
                </div>
                <div class="min-w-0 flex-1 px-4 md:grid md:grid-cols-2 md:gap-4">
                  <div>
                    <p class="text-sm font-medium text-indigo-600 truncate">{{ friend.nickname }}</p>
                    <p class="mt-2 flex items-center text-sm text-gray-500">
                      <EnvelopeIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-gray-400" />
                      <span class="truncate">{{ friend.email || '暂无邮箱' }}</span>
                    </p>
                  </div>
                  <div class="hidden md:block">
                    <div>
                      <p class="text-sm text-gray-900">
                        电话: {{ friend.phone || '暂无电话' }}
                      </p>
                      <p v-if="friend.groupId" class="mt-2 flex items-center text-sm text-gray-500">
                        <TagIcon class="flex-shrink-0 mr-1.5 h-5 w-5 text-gray-400" />
                        {{ getGroupName(friend.groupId) }}
                      </p>
                    </div>
                  </div>
                </div>
              </div>
              <div class="ml-5 flex items-center">
                <button
                  @click="toggleFavorite(friend)"
                  class="mr-3"
                >
                  <StarIcon v-if="friend.isFavorite" class="h-5 w-5 text-yellow-400" />
                  <StarIcon v-else class="h-5 w-5 text-gray-400" />
                </button>
                <button
                  @click="editFriend(friend)"
                  class="text-indigo-600 hover:text-indigo-900 mr-3"
                >
                  编辑
                </button>
                <button
                  @click="deleteFriend(friend.id)"
                  class="text-red-600 hover:text-red-900"
                >
                  删除
                </button>
              </div>
            </div>
          </li>
        </ul>
      </div>

      <!-- 添加/编辑好友模态框 -->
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
                    {{ isEditing ? '编辑好友' : '添加好友' }}
                  </h3>
                  <div class="mt-2">
                    <form @submit.prevent="saveFriend">
                      <div class="grid grid-cols-1 gap-y-6 gap-x-4 sm:grid-cols-6">
                        <div class="sm:col-span-6">
                          <label for="nickname" class="block text-sm font-medium text-gray-700">
                            昵称 *
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentFriend.nickname"
                              type="text"
                              name="nickname"
                              id="nickname"
                              required
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="email" class="block text-sm font-medium text-gray-700">
                            邮箱
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentFriend.email"
                              type="email"
                              name="email"
                              id="email"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="phone" class="block text-sm font-medium text-gray-700">
                            电话
                          </label>
                          <div class="mt-1">
                            <input
                              v-model="currentFriend.phone"
                              type="tel"
                              name="phone"
                              id="phone"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            />
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="groupId" class="block text-sm font-medium text-gray-700">
                            分组
                          </label>
                          <div class="mt-1">
                            <select
                              v-model="currentFriend.groupId"
                              id="groupId"
                              name="groupId"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            >
                              <option value="">无分组</option>
                              <option
                                v-for="group in friendGroups"
                                :key="group.id"
                                :value="group.id"
                              >
                                {{ group.name }}
                              </option>
                            </select>
                          </div>
                        </div>

                        <div class="sm:col-span-6">
                          <label for="notes" class="block text-sm font-medium text-gray-700">
                            备注
                          </label>
                          <div class="mt-1">
                            <textarea
                              v-model="currentFriend.notes"
                              id="notes"
                              name="notes"
                              rows="3"
                              class="shadow-sm focus:ring-indigo-500 focus:border-indigo-500 block w-full sm:text-sm border-gray-300 rounded-md"
                            ></textarea>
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
                @click="saveFriend"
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
import { MagnifyingGlassIcon, StarIcon, EnvelopeIcon, TagIcon } from '@heroicons/vue/24/outline'

// 好友数据类型
interface Friend {
  id: number
  nickname: string
  email: string
  phone: string
  groupId: number | null
  isFavorite: boolean
  notes: string
}

// 好友分组数据类型
interface FriendGroup {
  id: number
  name: string
}

// 响应式数据
const friends = ref<Friend[]>([])
const friendGroups = ref<FriendGroup[]>([])
const searchKeyword = ref('')
const showFavoritesOnly = ref(false)
const showModal = ref(false)
const isEditing = ref(false)
const currentFriend = ref<Friend>({
  id: 0,
  nickname: '',
  email: '',
  phone: '',
  groupId: null,
  isFavorite: false,
  notes: ''
})

// 计算属性：过滤后的好友列表
const filteredFriends = computed(() => {
  let result = friends.value
  
  // 根据搜索关键词过滤
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    result = result.filter(friend => 
      friend.nickname.toLowerCase().includes(keyword) ||
      (friend.email && friend.email.toLowerCase().includes(keyword)) ||
      (friend.phone && friend.phone.toLowerCase().includes(keyword))
    )
  }
  
  // 根据收藏状态过滤
  if (showFavoritesOnly.value) {
    result = result.filter(friend => friend.isFavorite)
  }
  
  return result
})

// 获取姓名首字母
const getInitials = (name: string) => {
  return name.charAt(0).toUpperCase()
}

// 获取分组名称
const getGroupName = (groupId: number) => {
  const group = friendGroups.value.find(g => g.id === groupId)
  return group ? group.name : '未知分组'
}

// 打开创建模态框
const openCreateModal = () => {
  isEditing.value = false
  currentFriend.value = {
    id: 0,
    nickname: '',
    email: '',
    phone: '',
    groupId: null,
    isFavorite: false,
    notes: ''
  }
  showModal.value = true
}

// 编辑好友
const editFriend = (friend: Friend) => {
  isEditing.value = true
  currentFriend.value = { ...friend }
  showModal.value = true
}

// 关闭模态框
const closeModal = () => {
  showModal.value = false
}

// 保存好友
const saveFriend = () => {
  if (isEditing.value) {
    // 编辑好友逻辑
    const index = friends.value.findIndex(f => f.id === currentFriend.value.id)
    if (index !== -1) {
      friends.value[index] = { ...currentFriend.value }
    }
  } else {
    // 添加好友逻辑
    const newFriend = {
      ...currentFriend.value,
      id: friends.value.length + 1
    }
    friends.value.push(newFriend)
  }
  closeModal()
}

// 删除好友
const deleteFriend = (id: number) => {
  if (confirm('确定要删除这个好友吗？')) {
    friends.value = friends.value.filter(friend => friend.id !== id)
  }
}

// 切换收藏状态
const toggleFavorite = (friend: Friend) => {
  const index = friends.value.findIndex(f => f.id === friend.id)
  if (index !== -1) {
    friends.value[index].isFavorite = !friends.value[index].isFavorite
  }
}

// 切换收藏筛选
const toggleFavoriteFilter = () => {
  showFavoritesOnly.value = !showFavoritesOnly.value
}

// 组件挂载时获取数据
onMounted(() => {
  // 模拟从API获取好友数据
  friends.value = [
    {
      id: 1,
      nickname: '张三',
      email: 'zhangsan@example.com',
      phone: '13800138000',
      groupId: 1,
      isFavorite: true,
      notes: '大学同学'
    },
    {
      id: 2,
      nickname: '李四',
      email: 'lisi@example.com',
      phone: '13800138001',
      groupId: 2,
      isFavorite: false,
      notes: '同事'
    }
  ]
  
  // 模拟从API获取分组数据
  friendGroups.value = [
    { id: 1, name: '家人' },
    { id: 2, name: '朋友' },
    { id: 3, name: '同事' }
  ]
})
</script>
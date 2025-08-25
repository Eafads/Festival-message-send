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
      <div v-if="showModal" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 9999; display: flex; align-items: center; justify-content: center;">
        <div style="background: white; padding: 30px; border-radius: 12px; min-width: 400px; max-width: 90%; box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);">
          <h3 style="margin-bottom: 24px; font-size: 20px; font-weight: 600; color: #111827;">
            {{ isEditing ? '编辑好友' : '添加好友' }}
          </h3>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">昵称 *</label>
            <input 
              v-model="currentFriend.nickname" 
              type="text" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
              placeholder="请输入昵称"
              required
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">邮箱</label>
            <input 
              v-model="currentFriend.email" 
              type="email" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
              placeholder="请输入邮箱"
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">电话</label>
            <input 
              v-model="currentFriend.phone" 
              type="tel" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;" 
              placeholder="请输入电话"
            />
          </div>
          
          <div style="margin-bottom: 20px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">分组</label>
            <select 
              v-model="currentFriend.groupId" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px;"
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
          
          <div style="margin-bottom: 24px;">
            <label style="display: block; margin-bottom: 8px; font-weight: 500; color: #374151;">备注</label>
            <textarea 
              v-model="currentFriend.notes" 
              rows="3" 
              style="width: 100%; padding: 10px; border: 1px solid #d1d5db; border-radius: 6px; font-size: 14px; resize: vertical;" 
              placeholder="请输入备注"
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
              @click="saveFriend" 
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
import { MagnifyingGlassIcon, StarIcon, EnvelopeIcon, TagIcon } from '@heroicons/vue/24/outline'
import { friendApi } from '../../services/apiService'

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
const loading = ref(false)
const error = ref('')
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
  error.value = ''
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

// 获取所有分组
const fetchGroups = async () => {
  try {
    const response = await friendApi.getAllGroups()
    friendGroups.value = response.data || []
  } catch (err: any) {
    error.value = '获取分组列表失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('获取分组列表失败:', err)
  }
}

// 保存好友
const saveFriend = async () => {
  loading.value = true
  error.value = ''
  
  try {
    if (isEditing.value) {
      // 编辑好友
      await friendApi.updateFriend(currentFriend.value.id, currentFriend.value)
    } else {
      // 创建好友
      await friendApi.createFriend(currentFriend.value)
    }
    
    // 重新获取好友列表
    await fetchFriends()
    closeModal()
  } catch (err: any) {
    error.value = '保存好友失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('保存好友失败:', err)
  } finally {
    loading.value = false
  }
}

// 删除好友
const deleteFriend = async (id: number) => {
  if (confirm('确定要删除这个好友吗？')) {
    loading.value = true
    error.value = ''
    
    try {
      await friendApi.deleteFriend(id)
      // 重新获取好友列表
      await fetchFriends()
    } catch (err: any) {
      error.value = '删除好友失败: ' + (err.response?.data?.message || err.message || '未知错误')
      console.error('删除好友失败:', err)
    } finally {
      loading.value = false
    }
  }
}

// 切换收藏状态
const toggleFavorite = async (friend: Friend) => {
  try {
    await friendApi.toggleFavorite(friend.id, !friend.isFavorite)
    // 重新获取好友列表
    await fetchFriends()
  } catch (err: any) {
    error.value = '切换收藏状态失败: ' + (err.response?.data?.message || err.message || '未知错误')
    console.error('切换收藏状态失败:', err)
  }
}

// 切换收藏筛选
const toggleFavoriteFilter = () => {
  showFavoritesOnly.value = !showFavoritesOnly.value
}

// 组件挂载时获取数据
onMounted(() => {
  fetchFriends()
  fetchGroups()
})
</script>
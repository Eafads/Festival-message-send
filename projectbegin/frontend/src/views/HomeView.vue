<template>
  <div class="px-4 py-6 sm:px-0">
    <div class="border-4 border-dashed border-gray-200 rounded-lg h-96 flex items-center justify-center">
      <div class="text-center">
        <h1 class="text-3xl font-bold text-gray-900 mb-4">欢迎使用传统节日问候助手</h1>
        <p class="text-lg text-gray-600 mb-8">帮助您在重要节日向亲朋好友发送问候</p>
        <button 
          @click="goToHolidays" 
          class="bg-indigo-600 text-white px-6 py-3 rounded-md text-lg font-medium hover:bg-indigo-700"
        >
          开始使用
        </button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

const goToHolidays = () => {
  router.push('/holidays')
}
</script>
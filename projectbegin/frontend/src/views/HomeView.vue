<template>
  <div class="px-4 py-6 sm:px-0">
    <div class="border-4 border-dashed border-gray-200 rounded-lg h-96 flex items-center justify-center">
      <div class="text-center">
        <h1 class="text-3xl font-bold text-gray-900 mb-4">欢迎使用传统节日问候助手</h1>
        <p class="text-lg text-gray-600 mb-8">帮助您在重要节日向亲朋好友发送问候</p>
        
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4 mt-8">
          <button 
            @click="goToHolidays" 
            class="bg-indigo-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-indigo-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <CalendarIcon class="h-6 w-6 mr-2" />
              <span>节日管理</span>
            </div>
          </button>
          
          <button 
            @click="goToFriends" 
            class="bg-green-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-green-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <UserGroupIcon class="h-6 w-6 mr-2" />
              <span>好友管理</span>
            </div>
          </button>
          
          <button 
            @click="goToTemplates" 
            class="bg-purple-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-purple-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <DocumentTextIcon class="h-6 w-6 mr-2" />
              <span>问候模板</span>
            </div>
          </button>
          
          <button 
            @click="goToScheduledGreetings" 
            class="bg-teal-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-teal-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <ClockIcon class="h-6 w-6 mr-2" />
              <span>定时发送</span>
            </div>
          </button>
          
          <button 
            @click="goToEmailLogs" 
            class="bg-yellow-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-yellow-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <EnvelopeIcon class="h-6 w-6 mr-2" />
              <span>邮件记录</span>
            </div>
          </button>
          
          <button 
            @click="goToSettings" 
            class="bg-blue-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-blue-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <CogIcon class="h-6 w-6 mr-2" />
              <span>系统设置</span>
            </div>
          </button>
          
          <button 
            @click="goToApiTest" 
            class="bg-gray-600 text-white px-6 py-4 rounded-md text-lg font-medium hover:bg-gray-700 transition duration-300 ease-in-out transform hover:scale-105"
          >
            <div class="flex items-center justify-center">
              <CommandLineIcon class="h-6 w-6 mr-2" />
              <span>API测试</span>
            </div>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { 
  CalendarIcon, 
  UserGroupIcon, 
  DocumentTextIcon, 
  ClockIcon,
  EnvelopeIcon, 
  CogIcon, 
  CommandLineIcon 
} from '@heroicons/vue/24/outline'

const router = useRouter()

const goToHolidays = () => {
  router.push('/holidays')
}

const goToFriends = () => {
  router.push('/friends')
}

const goToTemplates = () => {
  router.push('/templates')
}

const goToScheduledGreetings = () => {
  router.push('/scheduled-greetings')
}

const goToEmailLogs = () => {
  router.push('/email-logs')
}

const goToSettings = () => {
  router.push('/settings')
}

const goToApiTest = () => {
  router.push('/api-test')
}
</script>
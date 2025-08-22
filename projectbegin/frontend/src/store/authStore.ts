// src/store/authStore.ts
import { defineStore } from 'pinia'
import { authService, type AuthResponse, type UserResponse } from '../services/authService'

interface AuthState {
  user: UserResponse | null
  accessToken: string | null
  isAuthenticated: boolean
}

export const useAuthStore = defineStore('auth', {
  state: (): AuthState => ({
    user: null,
    accessToken: localStorage.getItem('accessToken') || null,
    isAuthenticated: !!localStorage.getItem('accessToken')
  }),

  actions: {
    async signup(username: string, email: string, password: string) {
      try {
        const response = await authService.signup({ username, email, password })
        return response
      } catch (error) {
        throw error
      }
    },

    async login(email: string, password: string) {
      try {
        const response: AuthResponse = await authService.login({ email, password })
        this.accessToken = response.token
        this.user = response.user
        this.isAuthenticated = true
        
        // 保存访问令牌到本地存储
        localStorage.setItem('accessToken', response.token)
        
        return response
      } catch (error) {
        throw error
      }
    },

    logout() {
      this.user = null
      this.accessToken = null
      this.isAuthenticated = false
      
      // 从本地存储中移除访问令牌
      localStorage.removeItem('accessToken')
    }
  }
})
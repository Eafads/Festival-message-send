import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/AboutView.vue')
    },
    {
      path: '/holidays',
      name: 'holidays',
      component: () => import('../views/holiday/HolidayView.vue')
    },
    {
      path: '/friends',
      name: 'friends',
      component: () => import('../views/friend/FriendView.vue')
    },
    {
      path: '/templates',
      name: 'templates',
      component: () => import('../views/template/TemplateView.vue')
    },
    {
      path: '/email-logs',
      name: 'email-logs',
      component: () => import('../views/EmailLogView.vue')
    },
    {
      path: '/test-email',
      name: 'test-email',
      component: () => import('../views/TestEmailView.vue')
    },
    {
      path: '/settings',
      name: 'settings',
      component: () => import('../views/SettingsView.vue')
    },
    {
      path: '/scheduled-greetings',
      name: 'scheduled-greetings',
      component: () => import('../views/ScheduledGreetingView.vue')
    },
    {
      path: '/api-test',
      name: 'api-test',
      component: () => import('../views/ApiTestView.vue')
    }
  ]
})

export default router
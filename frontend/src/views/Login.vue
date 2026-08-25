<template>
  <div class="min-h-screen flex items-center justify-center p-4">
    <div class="w-full max-w-6xl bg-white rounded-3xl shadow-2xl overflow-hidden flex animate-bounce-in">
      <!-- 左侧品牌展示 -->
      <div class="hidden lg:flex lg:w-1/2 bg-gradient-to-br from-blue-500 via-indigo-600 to-purple-700 p-12 flex-col justify-center items-center text-white relative overflow-hidden">
        <div class="absolute top-0 left-0 w-full h-full opacity-10">
          <div class="absolute top-10 left-10 w-32 h-32 bg-white rounded-full"></div>
          <div class="absolute bottom-20 right-20 w-40 h-40 bg-white rounded-full"></div>
          <div class="absolute top-1/2 left-1/4 w-24 h-24 bg-white rounded-full"></div>
        </div>
        <div class="relative z-10 text-center">
          <div class="text-6xl mb-6">🐾</div>
          <h1 class="text-4xl font-bold mb-4">流浪动物管理系统</h1>
          <p class="text-xl opacity-90">关爱每一个生命，守护流浪的温暖</p>
        </div>
      </div>
      
      <!-- 右侧登录表单 -->
      <div class="w-full lg:w-1/2 p-12 flex flex-col justify-center">
        <div class="max-w-md mx-auto w-full">
          <div class="mb-8">
            <h2 class="text-3xl font-bold text-gray-800 mb-2">欢迎回来</h2>
            <p class="text-gray-500">请登录您的账户以继续</p>
          </div>
          
          <form @submit.prevent="handleLogin" class="space-y-6">
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">用户名</label>
              <input
                v-model="formData.username"
                type="text"
                placeholder="请输入用户名"
                class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                required
              />
            </div>
            
            <div>
              <label class="block text-sm font-medium text-gray-700 mb-2">密码</label>
              <input
                v-model="formData.password"
                type="password"
                placeholder="请输入密码"
                class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                required
              />
            </div>
            
            <button
              type="submit"
              :disabled="loading"
              class="w-full py-3 px-4 bg-gradient-to-r from-blue-500 to-indigo-600 text-white font-medium rounded-lg hover:from-blue-600 hover:to-indigo-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 transform transition-all duration-300 hover:scale-105 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              <span v-if="!loading">登录</span>
              <span v-else>登录中...</span>
            </button>
          </form>
          
          <div class="mt-8 p-4 bg-blue-50 rounded-lg border border-blue-200">
            <p class="text-sm text-gray-600 text-center">
              <span class="font-medium">默认账号：</span>
              <span class="text-blue-600">admin</span> / 
              <span class="text-blue-600">123456</span>
            </p>
          </div>
        </div>
      </div>
    </div>
    
    <!-- Toast 提示 -->
    <Toast ref="toast" />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/store/auth'
import { login } from '@/api/auth'
import Toast from '@/components/Toast.vue'

const router = useRouter()
const authStore = useAuthStore()
const toast = ref(null)
const loading = ref(false)

const formData = reactive({
  username: '',
  password: ''
})

const handleLogin = async () => {
  loading.value = true
  try {
    const result = await login(formData.username, formData.password)
    
    if (result.code === 200) {
      authStore.login(result.data.username, result.data.token)
      toast.value.show(result.message, 'success')
      setTimeout(() => {
        router.push('/animals')
      }, 500)
    } else {
      toast.value.show(result.message, 'error')
    }
  } catch (error) {
    toast.value.show(error.message, 'error')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="min-h-screen">
    <!-- 导航栏 -->
    <nav class="bg-white shadow-md">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center h-16">
          <div class="flex items-center space-x-3">
            <span class="text-3xl">🐾</span>
            <h1 class="text-xl font-bold text-gray-800">流浪动物管理系统</h1>
          </div>
          
          <div class="flex items-center space-x-4">
            <span class="text-sm text-gray-600">欢迎，{{ authStore.username }}</span>
            <button
              @click="handleLogout"
              class="px-4 py-2 text-sm text-red-600 hover:bg-red-50 rounded-lg transition-colors duration-300"
            >
              退出登录
            </button>
          </div>
        </div>
      </div>
    </nav>
    
    <!-- 主内容区 -->
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <!-- 头部操作区 -->
      <div class="mb-8 flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <h2 class="text-2xl font-bold text-gray-800">流浪动物列表</h2>
        <button
          @click="goToRegister"
          class="px-6 py-3 bg-gradient-to-r from-blue-500 to-indigo-600 text-white font-medium rounded-lg hover:from-blue-600 hover:to-indigo-700 transform transition-all duration-300 hover:scale-105 shadow-md"
        >
          + 登记新动物
        </button>
      </div>
      
      <!-- 加载状态 -->
      <div v-if="loading" class="flex justify-center items-center py-20">
        <LoadingSpinner />
      </div>
      
      <!-- 空状态 -->
      <div v-else-if="animals.length === 0" class="text-center py-20">
        <div class="text-6xl mb-4">🐕</div>
        <p class="text-gray-500 text-lg">还没有登记的流浪动物</p>
      </div>
      
      <!-- 动物卡片列表 -->
      <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div
          v-for="animal in animals"
          :key="animal.id"
          class="bg-white rounded-xl shadow-md hover:shadow-xl transform hover:-translate-y-1 transition-all duration-300 overflow-hidden animate-fade-in"
        >
          <div class="p-6">
            <div class="flex justify-between items-start mb-4">
              <div>
                <h3 class="text-xl font-bold text-gray-800 mb-1">{{ animal.name }}</h3>
                <p class="text-sm text-gray-500">{{ formatDate(animal.createdAt) }}</p>
              </div>
              <button
                @click="confirmDelete(animal)"
                class="p-2 text-red-500 hover:bg-red-50 rounded-lg transition-colors duration-300"
                title="删除"
              >
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                </svg>
              </button>
            </div>
            
            <div class="space-y-2 text-sm">
              <div class="flex items-center">
                <span class="text-gray-500 w-20">物种：</span>
                <span class="text-gray-800 font-medium">{{ animal.species }}</span>
              </div>
              <div class="flex items-center">
                <span class="text-gray-500 w-20">年龄：</span>
                <span class="text-gray-800">{{ animal.age || '未知' }} 岁</span>
              </div>
              <div class="flex items-center">
                <span class="text-gray-500 w-20">性别：</span>
                <span class="text-gray-800">{{ animal.gender || '未知' }}</span>
              </div>
              <div class="flex items-center">
                <span class="text-gray-500 w-20">毛色：</span>
                <span class="text-gray-800">{{ animal.color || '未知' }}</span>
              </div>
              <div class="flex items-center">
                <span class="text-gray-500 w-20">健康状况：</span>
                <span class="text-gray-800">{{ animal.healthStatus || '未知' }}</span>
              </div>
              <div class="flex items-center">
                <span class="text-gray-500 w-20">发现地点：</span>
                <span class="text-gray-800">{{ animal.location || '未知' }}</span>
              </div>
              <div v-if="animal.description" class="pt-2 border-t border-gray-100">
                <span class="text-gray-500 block mb-1">描述：</span>
                <p class="text-gray-700 text-xs">{{ animal.description }}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 删除确认对话框 -->
    <ConfirmDialog
      ref="confirmDialog"
      @confirm="handleDelete"
    />
    
    <!-- Toast 提示 -->
    <Toast ref="toast" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/store/auth'
import { getAnimals, deleteAnimal } from '@/api/animal'
import ConfirmDialog from '@/components/ConfirmDialog.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import Toast from '@/components/Toast.vue'

const router = useRouter()
const authStore = useAuthStore()
const animals = ref([])
const loading = ref(false)
const confirmDialog = ref(null)
const toast = ref(null)
const animalToDelete = ref(null)

const fetchAnimals = async () => {
  loading.value = true
  try {
    const result = await getAnimals()
    if (result.code === 200) {
      animals.value = result.data
    }
  } catch (error) {
    toast.value.show(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const goToRegister = () => {
  router.push('/animals/register')
}

const confirmDelete = (animal) => {
  animalToDelete.value = animal
  confirmDialog.value.show(`确定要删除 "${animal.name}" 的记录吗？`)
}

const handleDelete = async () => {
  if (!animalToDelete.value) return
  
  try {
    const result = await deleteAnimal(animalToDelete.value.id)
    if (result.code === 200) {
      toast.value.show('删除成功', 'success')
      fetchAnimals()
    }
  } catch (error) {
    toast.value.show(error.message, 'error')
  }
}

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit'
  })
}

onMounted(() => {
  fetchAnimals()
})
</script>

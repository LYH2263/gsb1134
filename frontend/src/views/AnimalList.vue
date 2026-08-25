<template>
  <div class="min-h-screen">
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
    
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <div class="mb-8 flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4">
        <h2 class="text-2xl font-bold text-gray-800">流浪动物列表</h2>
        <button
          @click="goToRegister"
          class="px-6 py-3 bg-gradient-to-r from-blue-500 to-indigo-600 text-white font-medium rounded-lg hover:from-blue-600 hover:to-indigo-700 transform transition-all duration-300 hover:scale-105 shadow-md"
        >
          + 登记新动物
        </button>
      </div>

      <div class="mb-6 bg-white rounded-xl shadow-sm p-4">
        <div class="flex flex-wrap gap-4 mb-4">
          <div class="flex items-center gap-2 px-4 py-2 bg-green-50 rounded-lg">
            <span class="w-3 h-3 bg-green-500 rounded-full"></span>
            <span class="text-sm text-gray-600">待领养</span>
            <span class="text-lg font-bold text-green-600">{{ availableCount }}</span>
          </div>
          <div class="flex items-center gap-2 px-4 py-2 bg-blue-50 rounded-lg">
            <span class="w-3 h-3 bg-blue-500 rounded-full"></span>
            <span class="text-sm text-gray-600">已领养</span>
            <span class="text-lg font-bold text-blue-600">{{ adoptedCount }}</span>
          </div>
        </div>

        <div class="flex gap-2 border-b border-gray-200">
          <button
            v-for="tab in tabs"
            :key="tab.key"
            @click="setActiveTab(tab.key)"
            :class="[
              'px-5 py-2.5 text-sm font-medium rounded-t-lg transition-all duration-200',
              activeTab === tab.key
                ? 'text-blue-600 border-b-2 border-blue-600 bg-blue-50/50'
                : 'text-gray-500 hover:text-gray-700 hover:bg-gray-50'
            ]"
          >
            {{ tab.label }}
          </button>
        </div>
      </div>
      
      <div v-if="loading" class="flex justify-center items-center py-20">
        <LoadingSpinner />
      </div>
      
      <div v-else-if="filteredAnimals.length === 0" class="text-center py-20">
        <div class="text-6xl mb-4">🐕</div>
        <p class="text-gray-500 text-lg">
          {{ activeTab === 'all' ? '还没有登记的流浪动物' : activeTab === 'available' ? '暂无待领养动物' : '暂无已领养动物' }}
        </p>
      </div>
      
      <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div
          v-for="animal in filteredAnimals"
          :key="animal.id"
          class="bg-white rounded-xl shadow-md hover:shadow-xl transform hover:-translate-y-1 transition-all duration-300 overflow-hidden animate-fade-in"
        >
          <div class="p-6">
            <div class="flex justify-between items-start mb-4">
              <div class="flex items-start gap-3">
                <div>
                  <h3 class="text-xl font-bold text-gray-800 mb-1">{{ animal.name }}</h3>
                  <p class="text-sm text-gray-500">{{ formatDate(animal.createdAt) }}</p>
                </div>
                <span
                  :class="[
                    'px-2.5 py-1 text-xs font-semibold rounded-full',
                    animal.adoptionStatus === 'available'
                      ? 'bg-green-100 text-green-700'
                      : 'bg-blue-100 text-blue-700'
                  ]"
                >
                  {{ animal.adoptionStatus === 'available' ? '待领养' : '已领养' }}
                </span>
              </div>
              <button
                v-if="animal.adoptionStatus !== 'adopted'"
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

            <div class="mt-4 pt-4 border-t border-gray-100">
              <button
                v-if="animal.adoptionStatus === 'available'"
                @click="handleMarkAdopted(animal)"
                :disabled="markingId === animal.id"
                class="w-full py-2.5 bg-gradient-to-r from-green-500 to-emerald-600 text-white font-medium rounded-lg hover:from-green-600 hover:to-emerald-700 transition-all duration-300 disabled:opacity-50 disabled:cursor-not-allowed flex items-center justify-center gap-2"
              >
                <svg v-if="markingId === animal.id" class="animate-spin w-4 h-4" fill="none" viewBox="0 0 24 24">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                </svg>
                <span>{{ markingId === animal.id ? '处理中...' : '🏠 标记已领养' }}</span>
              </button>
              <div
                v-else
                class="w-full py-2.5 bg-gray-100 text-gray-500 font-medium rounded-lg text-center text-sm"
              >
                ✓ 已被领养
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <ConfirmDialog
      ref="confirmDialog"
      @confirm="handleDelete"
    />
    
    <Toast ref="toast" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/store/auth'
import { getAnimals, deleteAnimal, markAnimalAdopted } from '@/api/animal'
import { useAnimalFilter } from '@/composables/useAnimalFilter'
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
const markingId = ref(null)

const {
  activeTab,
  tabs,
  availableCount,
  adoptedCount,
  filteredAnimals,
  setActiveTab
} = useAnimalFilter(animals)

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

const handleMarkAdopted = async (animal) => {
  markingId.value = animal.id
  try {
    const result = await markAnimalAdopted(animal.id)
    if (result.code === 200) {
      toast.value.show(`已将 "${animal.name}" 标记为已领养`, 'success')
      fetchAnimals()
    }
  } catch (error) {
    toast.value.show(error.message, 'error')
  } finally {
    markingId.value = null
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

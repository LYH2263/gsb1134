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
          
          <button
            @click="goBack"
            class="px-4 py-2 text-sm text-gray-600 hover:bg-gray-50 rounded-lg transition-colors duration-300"
          >
            返回列表
          </button>
        </div>
      </div>
    </nav>
    
    <!-- 表单区域 -->
    <div class="max-w-3xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <div class="bg-white rounded-xl shadow-md p-8 animate-slide-up">
        <h2 class="text-2xl font-bold text-gray-800 mb-6">登记新的流浪动物</h2>
        
        <form @submit.prevent="handleSubmit" class="space-y-6">
          <!-- 基本信息 -->
          <div class="space-y-4">
            <h3 class="text-lg font-semibold text-gray-700 border-b pb-2">基本信息</h3>
            
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">
                  动物名称 <span class="text-red-500">*</span>
                </label>
                <input
                  v-model="formData.name"
                  type="text"
                  placeholder="例如：小白"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                  required
                />
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">
                  物种 <span class="text-red-500">*</span>
                </label>
                <select
                  v-model="formData.species"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                  required
                >
                  <option value="">请选择</option>
                  <option value="猫">猫</option>
                  <option value="狗">狗</option>
                  <option value="其他">其他</option>
                </select>
              </div>
            </div>
            
            <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">年龄</label>
                <input
                  v-model.number="formData.age"
                  type="number"
                  min="0"
                  placeholder="例如：2"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                />
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">性别</label>
                <select
                  v-model="formData.gender"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                >
                  <option value="">请选择</option>
                  <option value="雄性">雄性</option>
                  <option value="雌性">雌性</option>
                  <option value="未知">未知</option>
                </select>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">毛色</label>
                <input
                  v-model="formData.color"
                  type="text"
                  placeholder="例如：白色"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                />
              </div>
            </div>
          </div>
          
          <!-- 健康与位置 -->
          <div class="space-y-4">
            <h3 class="text-lg font-semibold text-gray-700 border-b pb-2">健康与位置</h3>
            
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">健康状况</label>
                <input
                  v-model="formData.healthStatus"
                  type="text"
                  placeholder="例如：健康、轻微外伤"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                />
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-700 mb-2">发现地点</label>
                <input
                  v-model="formData.location"
                  type="text"
                  placeholder="例如：公园东侧"
                  class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300"
                />
              </div>
            </div>
          </div>
          
          <!-- 详细描述 -->
          <div>
            <label class="block text-sm font-medium text-gray-700 mb-2">详细描述</label>
            <textarea
              v-model="formData.description"
              rows="4"
              placeholder="请描述动物的外观特征、行为习惯等详细信息..."
              class="w-full px-4 py-3 rounded-lg border border-gray-300 focus:border-blue-500 focus:ring-2 focus:ring-blue-200 outline-none transition-all duration-300 resize-none"
            ></textarea>
          </div>
          
          <!-- 按钮组 -->
          <div class="flex justify-end space-x-4 pt-4">
            <button
              type="button"
              @click="goBack"
              class="px-6 py-3 text-gray-700 bg-gray-100 hover:bg-gray-200 rounded-lg font-medium transition-colors duration-300"
            >
              取消
            </button>
            <button
              type="submit"
              :disabled="loading"
              class="px-6 py-3 bg-gradient-to-r from-blue-500 to-indigo-600 text-white font-medium rounded-lg hover:from-blue-600 hover:to-indigo-700 transform transition-all duration-300 hover:scale-105 disabled:opacity-50 disabled:cursor-not-allowed"
            >
              <span v-if="!loading">提交登记</span>
              <span v-else>提交中...</span>
            </button>
          </div>
        </form>
      </div>
    </div>
    
    <!-- Toast 提示 -->
    <Toast ref="toast" />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { createAnimal } from '@/api/animal'
import Toast from '@/components/Toast.vue'

const router = useRouter()
const toast = ref(null)
const loading = ref(false)

const formData = reactive({
  name: '',
  species: '',
  age: null,
  gender: '',
  color: '',
  healthStatus: '',
  location: '',
  description: ''
})

const handleSubmit = async () => {
  loading.value = true
  try {
    const result = await createAnimal(formData)
    if (result.code === 200) {
      toast.value.show('登记成功', 'success')
      setTimeout(() => {
        router.push('/animals')
      }, 1000)
    }
  } catch (error) {
    toast.value.show(error.message, 'error')
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.push('/animals')
}
</script>

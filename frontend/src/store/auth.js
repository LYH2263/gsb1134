import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || '')
  const username = ref(localStorage.getItem('username') || '')
  
  const isAuthenticated = ref(!!token.value)
  
  function login(user, userToken) {
    token.value = userToken
    username.value = user
    isAuthenticated.value = true
    localStorage.setItem('token', userToken)
    localStorage.setItem('username', user)
  }
  
  function logout() {
    token.value = ''
    username.value = ''
    isAuthenticated.value = false
    localStorage.removeItem('token')
    localStorage.removeItem('username')
  }
  
  return {
    token,
    username,
    isAuthenticated,
    login,
    logout
  }
})

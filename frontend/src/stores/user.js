import { ref, computed } from 'vue'

const token = ref(localStorage.getItem('token') || '')
const userId = ref(localStorage.getItem('userId') || null)
const username = ref(localStorage.getItem('username') || '')
const cash = ref(parseFloat(localStorage.getItem('cash')) || 0)

export function useUserStore() {
  const isLoggedIn = computed(() => !!token.value)
  
  const setUser = (userData) => {
    token.value = userData.token
    userId.value = userData.userId
    username.value = userData.username
    cash.value = userData.cash
    
    localStorage.setItem('token', userData.token)
    localStorage.setItem('userId', userData.userId)
    localStorage.setItem('username', userData.username)
    localStorage.setItem('cash', userData.cash)
  }
  
  const updateCash = (newCash) => {
    cash.value = newCash
    localStorage.setItem('cash', newCash)
  }
  
  const logout = () => {
    token.value = ''
    userId.value = null
    username.value = ''
    cash.value = 0
    
    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('username')
    localStorage.removeItem('cash')
  }
  
  return {
    token,
    userId,
    username,
    cash,
    isLoggedIn,
    setUser,
    updateCash,
    logout
  }
}

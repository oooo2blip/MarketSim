import api from './axios'

export const authApi = {
  register(data) {
    return api.post('/api/auth/register', data)
  },
  
  login(data) {
    return api.post('/api/auth/login', data)
  }
}

export const userApi = {
  getProfile() {
    return api.get('/api/users/me')
  },
  
  getAssets() {
    return api.get('/api/users/assets')
  }
}

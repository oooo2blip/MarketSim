import api from './axios'

export const marketApi = {
  getResources() {
    return api.get('/api/market/resources')
  },
  
  buy(data) {
    return api.post('/api/market/buy', data)
  },
  
  sell(data) {
    return api.post('/api/market/sell', data)
  }
}

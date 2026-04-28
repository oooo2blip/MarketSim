<template>
  <div class="market-container">
    <div class="header">
      <h1>交易市场</h1>
      <div class="cash-info">
        可用资金：<span class="cash-amount">¥{{ userStore.cash.toFixed(2) }}</span>
      </div>
    </div>
    
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
    <p v-else-if="successMessage" class="success-message">{{ successMessage }}</p>
    
    <div class="resource-grid">
      <div 
        v-for="resource in resources" 
        :key="resource.id" 
        class="resource-card"
      >
        <div class="resource-header">
          <h3 class="resource-name">{{ resource.name }}</h3>
          <span class="resource-symbol">{{ resource.symbol }}</span>
        </div>
        
        <div class="resource-price">
          <span class="price-label">当前价格</span>
          <span class="price-value">¥{{ resource.currentPrice.toFixed(2) }}</span>
        </div>
        
        <div class="resource-holding">
          <span class="holding-label">我的持仓</span>
          <span class="holding-value">{{ getHoldingQuantity(resource.id) }} 份</span>
        </div>
        
        <div class="trade-section">
          <div class="quantity-input">
            <label>数量：</label>
            <input 
              type="number" 
              v-model.number="tradeQuantities[resource.id]" 
              min="1"
              placeholder="输入数量"
            />
          </div>
          
          <div class="trade-buttons">
            <button 
              @click="handleBuy(resource)" 
              class="btn buy-btn"
              :disabled="loading"
            >
              买入
            </button>
            <button 
              @click="handleSell(resource)" 
              class="btn sell-btn"
              :disabled="loading"
            >
              卖出
            </button>
          </div>
        </div>
        
        <div class="price-info">
          <small>
            买入后价格 +1 &nbsp;|&nbsp; 卖出后价格 -1（最低 ¥1）
          </small>
        </div>
      </div>
    </div>
    
    <div v-if="resources.length === 0 && !loading" class="no-data">
      暂无资源数据
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { marketApi } from '../api/market'
import { userApi } from '../api/auth'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()

const resources = ref([])
const holdings = ref({})
const tradeQuantities = reactive({})
const loading = ref(false)
const errorMessage = ref('')
const successMessage = ref('')

const getHoldingQuantity = (resourceId) => {
  return holdings.value[resourceId] || 0
}

const loadResources = async () => {
  try {
    const response = await marketApi.getResources()
    resources.value = response.data
    
    response.data.forEach(resource => {
      if (!tradeQuantities[resource.id]) {
        tradeQuantities[resource.id] = 1
      }
    })
  } catch (error) {
    console.error('加载资源失败:', error)
  }
}

const loadHoldings = async () => {
  try {
    const response = await userApi.getAssets()
    const holdingsData = response.data.holdings || []
    
    holdings.value = {}
    holdingsData.forEach(h => {
      holdings.value[h.resourceId] = h.quantity
    })
    
    userStore.updateCash(response.data.cash)
  } catch (error) {
    console.error('加载持仓失败:', error)
  }
}

const clearMessages = () => {
  errorMessage.value = ''
  successMessage.value = ''
}

const handleBuy = async (resource) => {
  clearMessages()
  const quantity = tradeQuantities[resource.id] || 1
  
  if (quantity < 1) {
    errorMessage.value = '请输入有效的购买数量'
    return
  }
  
  const totalCost = resource.currentPrice * quantity
  if (userStore.cash < totalCost) {
    errorMessage.value = '余额不足'
    return
  }
  
  loading.value = true
  
  try {
    const response = await marketApi.buy({
      resourceId: resource.id,
      quantity: quantity
    })
    
    successMessage.value = `成功买入 ${quantity} 份 ${resource.name}，花费 ¥${totalCost.toFixed(2)}`
    
    userStore.updateCash(response.data.remainingCash)
    await loadResources()
    await loadHoldings()
    
    setTimeout(clearMessages, 3000)
  } catch (error) {
    errorMessage.value = error.response?.data?.message || '买入失败'
  } finally {
    loading.value = false
  }
}

const handleSell = async (resource) => {
  clearMessages()
  const quantity = tradeQuantities[resource.id] || 1
  
  if (quantity < 1) {
    errorMessage.value = '请输入有效的卖出数量'
    return
  }
  
  const holdingQuantity = getHoldingQuantity(resource.id)
  if (holdingQuantity < quantity) {
    errorMessage.value = `持仓数量不足，当前持仓：${holdingQuantity} 份`
    return
  }
  
  loading.value = true
  
  try {
    const response = await marketApi.sell({
      resourceId: resource.id,
      quantity: quantity
    })
    
    const totalRevenue = resource.currentPrice * quantity
    successMessage.value = `成功卖出 ${quantity} 份 ${resource.name}，获得 ¥${totalRevenue.toFixed(2)}`
    
    userStore.updateCash(response.data.remainingCash)
    await loadResources()
    await loadHoldings()
    
    setTimeout(clearMessages, 3000)
  } catch (error) {
    errorMessage.value = error.response?.data?.message || '卖出失败'
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  await loadResources()
  await loadHoldings()
})
</script>

<style scoped>
.market-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1rem;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
}

.header h1 {
  color: #2c3e50;
  margin: 0;
}

.cash-info {
  font-size: 1.1rem;
  color: #34495e;
}

.cash-amount {
  font-weight: 600;
  color: #27ae60;
  font-size: 1.2rem;
}

.error-message {
  background-color: #fdecea;
  color: #e74c3c;
  padding: 1rem;
  border-radius: 6px;
  margin-bottom: 1rem;
  text-align: center;
}

.success-message {
  background-color: #e8f5e9;
  color: #27ae60;
  padding: 1rem;
  border-radius: 6px;
  margin-bottom: 1rem;
  text-align: center;
}

.resource-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 1.5rem;
  margin-bottom: 2rem;
}

.resource-card {
  background: white;
  border-radius: 12px;
  padding: 1.5rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s, box-shadow 0.2s;
}

.resource-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
}

.resource-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
}

.resource-name {
  font-size: 1.25rem;
  color: #2c3e50;
  margin: 0;
}

.resource-symbol {
  background-color: #3498db;
  color: white;
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  font-size: 0.875rem;
  font-weight: 600;
}

.resource-price,
.resource-holding {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0.75rem 0;
  border-bottom: 1px solid #ecf0f1;
}

.resource-price:last-child,
.resource-holding:last-child {
  border-bottom: none;
}

.price-label,
.holding-label {
  color: #7f8c8d;
  font-size: 0.875rem;
}

.price-value {
  font-size: 1.5rem;
  font-weight: 700;
  color: #e67e22;
}

.holding-value {
  font-size: 1.1rem;
  font-weight: 600;
  color: #3498db;
}

.trade-section {
  margin-top: 1.5rem;
}

.quantity-input {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 1rem;
}

.quantity-input label {
  color: #34495e;
  font-weight: 500;
}

.quantity-input input {
  flex: 1;
  padding: 0.75rem;
  border: 2px solid #e0e0e0;
  border-radius: 6px;
  font-size: 1rem;
  text-align: center;
}

.quantity-input input:focus {
  outline: none;
  border-color: #3498db;
}

.trade-buttons {
  display: flex;
  gap: 1rem;
}

.btn {
  flex: 1;
  padding: 0.875rem;
  border: none;
  border-radius: 6px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.buy-btn {
  background-color: #27ae60;
  color: white;
}

.buy-btn:hover:not(:disabled) {
  background-color: #219a52;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(39, 174, 96, 0.4);
}

.sell-btn {
  background-color: #e74c3c;
  color: white;
}

.sell-btn:hover:not(:disabled) {
  background-color: #c0392b;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(231, 76, 60, 0.4);
}

.price-info {
  margin-top: 1rem;
  text-align: center;
  color: #95a5a6;
  font-size: 0.75rem;
}

.no-data {
  text-align: center;
  color: #7f8c8d;
  padding: 3rem;
  font-size: 1.1rem;
}
</style>

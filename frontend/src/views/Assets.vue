<template>
  <div class="assets-container">
    <h1>我的资产</h1>
    
    <div class="summary-card">
      <div class="summary-item">
        <span class="summary-label">账户现金</span>
        <span class="summary-value cash">¥{{ cash.toFixed(2) }}</span>
      </div>
      <div class="summary-item">
        <span class="summary-label">持仓市值</span>
        <span class="summary-value holding">¥{{ holdingsValue.toFixed(2) }}</span>
      </div>
      <div class="summary-item total">
        <span class="summary-label">总资产</span>
        <span class="summary-value">¥{{ totalAssets.toFixed(2) }}</span>
      </div>
    </div>
    
    <h2>持仓明细</h2>
    
    <div v-if="holdings.length === 0" class="no-holdings">
      暂无持仓，去<a href="/">市场</a>购买吧！
    </div>
    
    <table v-else class="holdings-table">
      <thead>
        <tr>
          <th>资源名称</th>
          <th>代码</th>
          <th>持有数量</th>
          <th>当前价格</th>
          <th>市值</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="holding in holdings" :key="holding.resourceId">
          <td class="resource-name">{{ holding.resourceName }}</td>
          <td class="resource-symbol">
            <span class="symbol-badge">{{ holding.resourceSymbol }}</span>
          </td>
          <td class="quantity">{{ holding.quantity }} 份</td>
          <td class="price">¥{{ holding.currentPrice.toFixed(2) }}</td>
          <td class="market-value">¥{{ (holding.quantity * holding.currentPrice).toFixed(2) }}</td>
        </tr>
      </tbody>
      <tfoot>
        <tr>
          <td colspan="4" class="total-label">合计</td>
          <td class="total-value">¥{{ holdingsValue.toFixed(2) }}</td>
        </tr>
      </tfoot>
    </table>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { userApi } from '../api/auth'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()

const cash = ref(0)
const holdings = ref([])

const holdingsValue = computed(() => {
  return holdings.value.reduce((total, h) => {
    return total + (h.quantity * h.currentPrice)
  }, 0)
})

const totalAssets = computed(() => {
  return cash.value + holdingsValue.value
})

const loadAssets = async () => {
  try {
    const response = await userApi.getAssets()
    cash.value = response.data.cash
    holdings.value = response.data.holdings || []
    
    userStore.updateCash(response.data.cash)
  } catch (error) {
    console.error('加载资产失败:', error)
  }
}

onMounted(() => {
  loadAssets()
})
</script>

<style scoped>
.assets-container {
  max-width: 1000px;
  margin: 0 auto;
  padding: 0 1rem;
}

h1 {
  color: #2c3e50;
  margin-bottom: 2rem;
}

h2 {
  color: #2c3e50;
  margin: 2rem 0 1rem;
  font-size: 1.25rem;
}

.summary-card {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1.5rem;
  margin-bottom: 2rem;
}

.summary-item {
  background: white;
  padding: 1.5rem;
  border-radius: 12px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.summary-item.total {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.summary-item.total .summary-label,
.summary-item.total .summary-value {
  color: white;
}

.summary-label {
  font-size: 0.875rem;
  color: #7f8c8d;
}

.summary-value {
  font-size: 1.75rem;
  font-weight: 700;
  color: #2c3e50;
}

.summary-value.cash {
  color: #27ae60;
}

.summary-value.holding {
  color: #3498db;
}

.no-holdings {
  background: white;
  padding: 3rem;
  border-radius: 12px;
  text-align: center;
  color: #7f8c8d;
  font-size: 1.1rem;
}

.no-holdings a {
  color: #3498db;
  text-decoration: none;
  font-weight: 600;
}

.no-holdings a:hover {
  text-decoration: underline;
}

.holdings-table {
  width: 100%;
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  border-collapse: collapse;
}

.holdings-table thead {
  background-color: #2c3e50;
  color: white;
}

.holdings-table th,
.holdings-table td {
  padding: 1rem 1.5rem;
  text-align: left;
}

.holdings-table th {
  font-weight: 600;
  font-size: 0.875rem;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.holdings-table tbody tr {
  border-bottom: 1px solid #ecf0f1;
  transition: background-color 0.2s;
}

.holdings-table tbody tr:hover {
  background-color: #f8f9fa;
}

.holdings-table tbody tr:last-child {
  border-bottom: none;
}

.resource-name {
  font-weight: 600;
  color: #2c3e50;
}

.symbol-badge {
  background-color: #3498db;
  color: white;
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  font-size: 0.875rem;
  font-weight: 600;
}

.quantity {
  color: #34495e;
}

.price {
  color: #e67e22;
  font-weight: 500;
}

.market-value {
  color: #27ae60;
  font-weight: 600;
}

.holdings-table tfoot {
  background-color: #f8f9fa;
  font-weight: 600;
}

.holdings-table tfoot td {
  padding: 1rem 1.5rem;
}

.total-label {
  text-align: right;
  color: #2c3e50;
  font-size: 1rem;
}

.total-value {
  color: #27ae60;
  font-size: 1.25rem;
}
</style>

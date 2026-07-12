<template>
  <div class="page">
    <div class="container container-narrow">
      <h2 class="page-title">我的订单</h2>

      <!-- Status filter -->
      <el-radio-group v-model="statusFilter" @change="loadOrders" style="margin-bottom:24px">
        <el-radio-button value="all">全部</el-radio-button>
        <el-radio-button :value="0">待支付</el-radio-button>
        <el-radio-button :value="1">已支付</el-radio-button>
        <el-radio-button :value="2">已取消</el-radio-button>
      </el-radio-group>

      <div v-if="orders.length > 0" class="order-list">
        <div v-for="order in orders" :key="order.id" class="order-card" @click="$router.push(`/order/${order.id}`)">
          <div class="order-head">
            <span class="order-no">{{ order.orderNo || order.id }}</span>
            <span class="order-status" :class="statusClass(order.status)">{{ formatStatus(order.status) }}</span>
          </div>
          <div class="order-body">
            <span class="order-items">
              <template v-for="(item, idx) in (order.items || [])" :key="idx">
                {{ item.name || item.productName }} × {{ item.quantity }}<span v-if="idx < order.items.length - 1">、</span>
              </template>
            </span>
          </div>
          <div class="order-foot">
            <span class="order-date">{{ order.createTime }}</span>
            <div class="order-foot-right">
              <button v-if="order.status === 0" class="btn btn-sm" @click.stop="payOrder(order.id)">去支付</button>
              <button v-if="order.status === 0" class="btn btn-sm btn-outline" @click.stop="cancelOrder(order.id)">取消</button>
              <span class="order-amount">¥{{ order.totalAmount }}</span>
            </div>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">
        <p class="empty-text">还没有订单</p>
        <router-link to="/products" class="btn">去购物</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { isLoggedIn } from '../utils/auth'
import { orderApi } from '../api/order'
import { ElMessage, ElMessageBox } from 'element-plus'
import { statusText } from '../utils/order'

const router = useRouter()
const orders = ref([])
const statusFilter = ref('all')

function formatStatus(status) {
  if (typeof status === 'number') return statusText(status)
  return status || '待处理'
}

function statusClass(status) {
  const text = formatStatus(status)
  const map = { '待支付': 'status-pending', '已支付': 'status-paid', '已取消': 'status-cancel', '已完成': 'status-done', '已退款': 'status-cancel' }
  return map[text] || ''
}

async function payOrder(id) {
  try {
    await ElMessageBox.confirm('确定支付该订单吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '返回', type: 'warning', lockScroll: false })
    await orderApi.pay(id)
    ElMessage.success('支付成功')
    loadOrders()
  } catch (e) { /* user cancelled or error */ }
}

async function cancelOrder(id) {
  try {
    await ElMessageBox.confirm('确定取消该订单吗？', '提示', { confirmButtonText: '确定', cancelButtonText: '返回', type: 'warning', lockScroll: false })
    await orderApi.cancel(id)
    ElMessage.success('订单已取消')
    loadOrders()
  } catch (e) { /* user cancelled or error */ }
}

async function loadOrders() {
  try {
    const res = await orderApi.list({ status: statusFilter.value === 'all' ? null : statusFilter.value })
    orders.value = res.data || []
  } catch (e) { console.warn('Order service not available') }
}

onMounted(async () => {
  if (!isLoggedIn()) { router.push('/login'); return }
  loadOrders()
})
</script>

<style scoped>
.page { padding: 48px 0; }
.container-narrow { max-width: 680px; }
.page-title { font-family: var(--font-display); font-size: 24px; font-weight: 600; margin-bottom: 32px; }

.order-list { display: flex; flex-direction: column; gap: 12px; }
.order-card {
  padding: 20px 24px; background: var(--color-surface); border: 1px solid var(--color-border-light);
  border-radius: var(--radius-sm); cursor: pointer; transition: all var(--transition);
}
.order-card:hover { border-color: var(--color-border); box-shadow: var(--shadow-sm); }

.order-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px; }
.order-no { font-size: 13px; color: var(--color-text-sub); font-family: var(--font-mono); }
.order-status { font-size: 12px; padding: 2px 10px; border-radius: 2px; font-weight: 500; }
.status-pending { background: #FFF5E6; color: #B87A14; }
.status-paid { background: #E8F4E8; color: #3D7A3D; }
.status-cancel { background: #F0F0F0; color: #999; }
.status-done { background: #E8EEF4; color: #4A6A8A; }

.order-body { margin-bottom: 10px; }
.order-items { font-size: 14px; color: var(--color-text); }

.order-foot { display: flex; justify-content: space-between; align-items: center; }
.order-date { font-size: 12px; color: var(--color-text-sub); }
.order-foot-right { display: flex; align-items: center; gap: 12px; }
.order-amount { font-size: 16px; font-weight: 600; }

.empty-state { display: flex; flex-direction: column; align-items: center; justify-content: center; text-align: center; padding: 40px 0; }
.empty-text { font-size: 15px; color: var(--color-text-sub); margin-bottom: 20px; }
</style>

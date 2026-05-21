<template>
  <view class="contract-list-page">
    <!-- 筛选栏 -->
    <view class="filter-bar">
      <picker mode="selector" :range="statusOptions" range-key="label" @change="onStatusChange">
        <view class="filter-item">
          <text>{{ selectedStatus || '全部状态' }}</text>
        </view>
      </picker>
    </view>

    <!-- 合同列表 -->
    <scroll-view scroll-y class="contract-list" @scrolltolower="loadMore">
      <view 
        v-for="contract in contractList" 
        :key="contract.id" 
        class="contract-card"
        @click="goDetail(contract.id)"
      >
        <view class="contract-header">
          <text class="contract-no">合同编号：{{ contract.contractNo }}</text>
          <text 
            class="status-tag" 
            :class="{
              'status-active': contract.status === 1,
              'status-expired': contract.status === 2,
              'status-terminated': contract.status === 3
            }"
          >
            {{ getStatusText(contract.status) }}
          </text>
        </view>
        
        <view class="contract-info">
          <view class="info-row">
            <text class="label">房源：</text>
            <text class="value">{{ contract.houseTitle }}</text>
          </view>
          <view class="info-row">
            <text class="label">租客：</text>
            <text class="value">{{ contract.tenantName }}</text>
          </view>
          <view class="info-row">
            <text class="label">租金：</text>
            <text class="value price">¥{{ contract.rent }}/月</text>
          </view>
          <view class="info-row">
            <text class="label">租期：</text>
            <text class="value">{{ formatDate(contract.startDate) }} 至 {{ formatDate(contract.endDate) }}</text>
          </view>
        </view>

        <view class="contract-footer">
          <button class="btn-detail" size="mini" @click.stop="goDetail(contract.id)">
            查看详情
          </button>
        </view>
      </view>

      <!-- 加载更多提示 -->
      <view class="load-more" v-if="contractList.length > 0">
        <text v-if="loading">加载中...</text>
        <text v-else-if="!hasMore">没有更多了</text>
        <text v-else>上拉加载更多</text>
      </view>

      <!-- 空状态 -->
      <view v-if="!loading && contractList.length === 0" class="empty-state">
        <text class="empty-icon">📄</text>
        <text class="empty-text">暂无合同数据</text>
      </view>
    </scroll-view>
  </view>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { pageContract } from '../../api/contract'

const contractList = ref([])
const loading = ref(false)
const hasMore = ref(true)

const queryForm = reactive({
  pageNum: 1,
  pageSize: 10,
  status: null
})

const statusOptions = [
  { label: '全部状态', value: null },
  { label: '履行中', value: 1 },
  { label: '已到期', value: 2 },
  { label: '已终止', value: 3 }
]

const selectedStatus = ref('')

const getStatusText = (status) => {
  const statusMap = {
    1: '履行中',
    2: '已到期',
    3: '已终止'
  }
  return statusMap[status] || '未知'
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

const loadData = async (isLoadMore = false) => {
  if (loading.value) return
  
  loading.value = true
  try {
    const res = await pageContract(queryForm)
    
    if (isLoadMore) {
      contractList.value = [...contractList.value, ...res.data.list]
    } else {
      contractList.value = res.data.list
    }
    
    // 判断是否还有更多数据
    hasMore.value = contractList.value.length < res.data.total
    
    if (!isLoadMore && res.data.list.length === 0) {
      uni.showToast({
        title: '暂无数据',
        icon: 'none'
      })
    }
  } catch (error) {
    console.error('加载合同失败:', error)
  } finally {
    loading.value = false
  }
}

const loadMore = () => {
  if (!hasMore.value || loading.value) return
  queryForm.pageNum++
  loadData(true)
}

const onStatusChange = (e) => {
  const index = e.detail.value
  const option = statusOptions[index]
  queryForm.status = option.value
  queryForm.pageNum = 1
  selectedStatus.value = option.label
  loadData()
}

const goDetail = (id) => {
  uni.showToast({
    title: '合同详情功能开发中',
    icon: 'none'
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.contract-list-page {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.filter-bar {
  padding: 20rpx;
  background-color: #ffffff;
  margin-bottom: 20rpx;
}

.filter-item {
  padding: 10rpx 20rpx;
  background-color: #f5f5f5;
  border-radius: 10rpx;
  font-size: 28rpx;
  display: inline-block;
}

.contract-list {
  height: calc(100vh - 120rpx);
  padding: 0 20rpx 20rpx;
}

.contract-card {
  background-color: #ffffff;
  border-radius: 20rpx;
  padding: 30rpx;
  margin-bottom: 20rpx;
}

.contract-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20rpx;
  padding-bottom: 20rpx;
  border-bottom: 1rpx solid #f5f5f5;
}

.contract-no {
  font-size: 28rpx;
  color: #666666;
}

.status-tag {
  padding: 5rpx 15rpx;
  border-radius: 5rpx;
  font-size: 24rpx;
}

.status-active {
  background-color: #e1f3d8;
  color: #67c23a;
}

.status-expired {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.status-terminated {
  background-color: #f4f4f5;
  color: #909399;
}

.contract-info {
  margin-bottom: 20rpx;
}

.info-row {
  display: flex;
  margin-bottom: 15rpx;
  font-size: 28rpx;
}

.label {
  color: #999999;
  width: 120rpx;
  flex-shrink: 0;
}

.value {
  color: #333333;
  flex: 1;
}

.price {
  color: #f56c6c;
  font-weight: bold;
}

.contract-footer {
  display: flex;
  justify-content: flex-end;
  gap: 20rpx;
}

.btn-detail {
  padding: 10rpx 30rpx;
  border-radius: 10rpx;
  font-size: 26rpx;
  background-color: #f5f5f5;
  color: #333333;
}

.load-more {
  text-align: center;
  padding: 30rpx;
  color: #999999;
  font-size: 26rpx;
}

.empty-state {
  text-align: center;
  padding: 100rpx 0;
}

.empty-icon {
  font-size: 100rpx;
  display: block;
  margin-bottom: 20rpx;
}

.empty-text {
  font-size: 28rpx;
  color: #999999;
  display: block;
}
</style>

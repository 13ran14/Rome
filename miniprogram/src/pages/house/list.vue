<template>
  <view class="house-list-page">
    <!-- 搜索栏 -->
    <view class="search-bar">
      <input 
        v-model="queryForm.keyword" 
        class="search-input" 
        placeholder="搜索标题/地址/小区"
        @confirm="loadData"
      />
      <button class="search-btn" @click="loadData">搜索</button>
    </view>

    <!-- 筛选条件 -->
    <view class="filter-bar">
      <picker mode="selector" :range="statusOptions" range-key="label" @change="onStatusChange">
        <view class="filter-item">
          <text>{{ selectedStatus || '全部状态' }}</text>
        </view>
      </picker>
      <view class="filter-item" @click="showAddHouse">
        <text>+ 新增房源</text>
      </view>
    </view>

    <!-- 房源列表 -->
    <scroll-view scroll-y class="house-list" @scrolltolower="loadMore">
      <view 
        v-for="house in houseList" 
        :key="house.id" 
        class="house-card"
        @click="goDetail(house.id)"
      >
        <image 
          class="house-image" 
          src="https://via.placeholder.com/300x200?text=房源图片" 
          mode="aspectFill"
        />
        <view class="house-info">
          <text class="house-title">{{ house.title }}</text>
          <view class="house-price">
            <text class="price">¥{{ house.price }}</text>
            <text class="unit">/月</text>
          </view>
          <view class="house-detail">
            <text>{{ house.layout }} | {{ house.area }}㎡ | {{ house.floor }}层</text>
          </view>
          <view class="house-address">
            <text>{{ house.address }}</text>
          </view>
          <view class="house-status">
            <text 
              class="status-tag" 
              :class="{
                'status-on': house.status === 1,
                'status-off': house.status === 0,
                'status-rented': house.status === -1
              }"
            >
              {{ house.status === 1 ? '上架' : house.status === 0 ? '下架' : '已租' }}
            </text>
          </view>
        </view>
      </view>

      <!-- 加载更多提示 -->
      <view class="load-more" v-if="houseList.length > 0">
        <text v-if="loading">加载中...</text>
        <text v-else-if="!hasMore">没有更多了</text>
        <text v-else>上拉加载更多</text>
      </view>
    </scroll-view>
  </view>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { pageHouse } from '../../api/house'

const houseList = ref([])
const loading = ref(false)
const hasMore = ref(true)

const queryForm = reactive({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  status: null
})

const statusOptions = [
  { label: '全部状态', value: null },
  { label: '上架', value: 1 },
  { label: '下架', value: 0 },
  { label: '已租', value: -1 }
]

const selectedStatus = ref('')

const loadData = async (isLoadMore = false) => {
  if (loading.value) return
  
  loading.value = true
  try {
    const res = await pageHouse(queryForm)
    
    if (isLoadMore) {
      houseList.value = [...houseList.value, ...res.data.list]
    } else {
      houseList.value = res.data.list
    }
    
    // 判断是否还有更多数据
    hasMore.value = houseList.value.length < res.data.total
    
    if (!isLoadMore && res.data.list.length === 0) {
      uni.showToast({
        title: '暂无数据',
        icon: 'none'
      })
    }
  } catch (error) {
    console.error('加载房源失败:', error)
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
  uni.navigateTo({
    url: `/pages/house/detail?id=${id}`
  })
}

const showAddHouse = () => {
  uni.showToast({
    title: '请使用PC端新增房源',
    icon: 'none'
  })
}

// 下拉刷新
onMounted(() => {
  loadData()
})
</script>

<style scoped>
.house-list-page {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.search-bar {
  display: flex;
  padding: 20rpx;
  background-color: #ffffff;
}

.search-input {
  flex: 1;
  height: 70rpx;
  background-color: #f5f5f5;
  border-radius: 10rpx;
  padding: 0 20rpx;
  font-size: 28rpx;
}

.search-btn {
  margin-left: 20rpx;
  padding: 0 30rpx;
  height: 70rpx;
  line-height: 70rpx;
  background-color: #667eea;
  color: #ffffff;
  border-radius: 10rpx;
  font-size: 28rpx;
}

.filter-bar {
  display: flex;
  justify-content: space-between;
  padding: 20rpx;
  background-color: #ffffff;
  margin-bottom: 20rpx;
}

.filter-item {
  padding: 10rpx 20rpx;
  background-color: #f5f5f5;
  border-radius: 10rpx;
  font-size: 28rpx;
}

.house-list {
  height: calc(100vh - 200rpx);
  padding: 0 20rpx 20rpx;
}

.house-card {
  background-color: #ffffff;
  border-radius: 20rpx;
  margin-bottom: 20rpx;
  overflow: hidden;
}

.house-image {
  width: 100%;
  height: 400rpx;
}

.house-info {
  padding: 20rpx;
}

.house-title {
  font-size: 32rpx;
  font-weight: bold;
  display: block;
  margin-bottom: 10rpx;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.house-price {
  margin-bottom: 10rpx;
}

.price {
  font-size: 40rpx;
  color: #f56c6c;
  font-weight: bold;
}

.unit {
  font-size: 24rpx;
  color: #999999;
}

.house-detail,
.house-address {
  font-size: 26rpx;
  color: #666666;
  margin-bottom: 10rpx;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.house-status {
  margin-top: 10rpx;
}

.status-tag {
  padding: 5rpx 15rpx;
  border-radius: 5rpx;
  font-size: 24rpx;
}

.status-on {
  background-color: #e1f3d8;
  color: #67c23a;
}

.status-off {
  background-color: #f4f4f5;
  color: #909399;
}

.status-rented {
  background-color: #fdf6ec;
  color: #e6a23c;
}

.load-more {
  text-align: center;
  padding: 30rpx;
  color: #999999;
  font-size: 26rpx;
}
</style>

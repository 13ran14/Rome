<template>
  <div class="tenant-detail" v-loading="loading">
    <el-card v-if="houseInfo">
      <h2>{{ houseInfo.title }}</h2>
      <div class="detail-content">
        <div class="info-section">
          <p class="price">¥{{ houseInfo.price }}<span>/月</span></p>
          <p class="basic-info">
            {{ houseInfo.layout }} | {{ houseInfo.area }}㎡ | {{ houseInfo.floor }}/{{ houseInfo.totalFloor }}层 | {{ houseInfo.orientation }}
          </p>
          <p class="address">{{ houseInfo.address }}</p>
        </div>

        <el-divider />

        <div class="detail-section">
          <h3>房源描述</h3>
          <p>{{ houseInfo.description || '暂无描述' }}</p>
        </div>

        <el-divider />

        <div class="contact-section">
          <el-button type="primary" size="large" @click="copyShareLink">
            <el-icon><Share /></el-icon>
            分享房源
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const route = useRoute()
const loading = ref(false)
const houseInfo = ref(null)

const loadDetail = async () => {
  loading.value = true
  try {
    const res = await request.get(`/house/public/${route.params.id}`)
    houseInfo.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const copyShareLink = () => {
  const link = `${window.location.origin}/tenant/share/${houseInfo.value.shareCode || ''}`
  navigator.clipboard.writeText(link)
  ElMessage.success('链接已复制')
}

onMounted(() => {
  loadDetail()
})
</script>

<style scoped>
.tenant-detail {
  max-width: 1200px;
  margin: 0 auto;
}

.price {
  font-size: 32px;
  color: #f56c6c;
  font-weight: bold;
  margin-bottom: 15px;
}

.price span {
  font-size: 16px;
  font-weight: normal;
}

.basic-info,
.address {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
}

.detail-section h3 {
  margin-bottom: 10px;
  color: #303133;
}

.detail-section p {
  line-height: 1.8;
  color: #606266;
}

.contact-section {
  text-align: center;
  margin-top: 30px;
}
</style>

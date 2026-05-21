<template>
  <div class="share-view" v-loading="loading">
    <el-card v-if="houseInfo" class="share-card">
      <h2>{{ houseInfo.title }}</h2>
      <div class="share-content">
        <p class="price">¥{{ houseInfo.price }}<span>/月</span></p>
        <p class="info">{{ houseInfo.layout }} | {{ houseInfo.area }}㎡</p>
        <p class="address">{{ houseInfo.address }}</p>
        <el-divider />
        <p class="description">{{ houseInfo.description || '暂无描述' }}</p>
        <el-button type="primary" size="large" style="margin-top: 20px; width: 100%">
          联系中介
        </el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '@/utils/request'

const route = useRoute()
const loading = ref(false)
const houseInfo = ref(null)

const loadDetail = async () => {
  loading.value = true
  try {
    const res = await request.get(`/house/public/share/${route.params.code}`)
    houseInfo.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDetail()
})
</script>

<style scoped>
.share-view {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 80vh;
}

.share-card {
  max-width: 600px;
  width: 100%;
}

.price {
  font-size: 36px;
  color: #f56c6c;
  font-weight: bold;
  text-align: center;
  margin-bottom: 15px;
}

.price span {
  font-size: 18px;
  font-weight: normal;
}

.info,
.address {
  text-align: center;
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
}

.description {
  line-height: 1.8;
  color: #606266;
}
</style>

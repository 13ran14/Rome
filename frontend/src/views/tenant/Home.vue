<template>
  <div class="tenant-home">
    <el-card class="search-card">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="城市">
          <el-input v-model="queryForm.city" placeholder="请输入城市" />
        </el-form-item>
        <el-form-item label="关键词">
          <el-input v-model="queryForm.keyword" placeholder="标题/小区/地址" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="queryForm.minPrice" placeholder="最低" :min="0" style="width: 120px" />
          <span style="margin: 0 5px">-</span>
          <el-input-number v-model="queryForm.maxPrice" placeholder="最高" :min="0" style="width: 120px" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">搜索</el-button>
          <el-button @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="6" v-for="house in houseList" :key="house.id">
        <el-card class="house-card" :body-style="{ padding: '0px' }" @click="goDetail(house.id)">
          <div class="house-image">
            <img src="https://via.placeholder.com/300x200?text=房源图片" alt="" />
          </div>
          <div style="padding: 14px">
            <h3 class="house-title">{{ house.title }}</h3>
            <p class="house-price">¥{{ house.price }}<span>/月</span></p>
            <p class="house-info">{{ house.layout }} | {{ house.area }}㎡ | {{ house.floor }}层</p>
            <p class="house-address">{{ house.address }}</p>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-pagination
      v-model:current-page="queryForm.pageNum"
      v-model:page-size="queryForm.pageSize"
      :total="total"
      layout="total, prev, pager, next"
      @current-change="loadData"
      style="margin-top: 20px; justify-content: center"
    />
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '@/utils/request'

const router = useRouter()
const houseList = ref([])
const total = ref(0)

const queryForm = reactive({
  pageNum: 1,
  pageSize: 12,
  city: '',
  keyword: '',
  minPrice: null,
  maxPrice: null
})

const loadData = async () => {
  try {
    const res = await request.get('/house/public/page', { params: queryForm })
    houseList.value = res.data.list
    total.value = res.data.total
  } catch (error) {
    console.error(error)
  }
}

const resetQuery = () => {
  queryForm.city = ''
  queryForm.keyword = ''
  queryForm.minPrice = null
  queryForm.maxPrice = null
  queryForm.pageNum = 1
  loadData()
}

const goDetail = (id) => {
  router.push(`/tenant/detail/${id}`)
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.search-card {
  margin-bottom: 20px;
}

.house-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: transform 0.3s;
}

.house-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.house-image img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.house-title {
  font-size: 16px;
  margin-bottom: 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.house-price {
  color: #f56c6c;
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 8px;
}

.house-price span {
  font-size: 14px;
  font-weight: normal;
}

.house-info,
.house-address {
  font-size: 13px;
  color: #909399;
  margin-bottom: 5px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
</style>

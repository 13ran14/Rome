<template>
  <div class="tag-list">
    <el-card>
      <h3>标签管理</h3>
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column prop="name" label="标签名称" />
        <el-table-column prop="category" label="分类" />
        <el-table-column prop="color" label="颜色">
          <template #default="{ row }">
            <span :style="{ color: row.color }">{{ row.color }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { listAllTags } from '@/api/tag'

const loading = ref(false)
const tableData = ref([])

const loadData = async () => {
  loading.value = true
  try {
    const res = await listAllTags()
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadData()
})
</script>

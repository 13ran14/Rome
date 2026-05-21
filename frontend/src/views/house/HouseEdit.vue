<template>
  <div class="house-edit">
    <el-card>
      <h3>{{ isEdit ? '编辑房源' : '新增房源' }}</h3>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="租金" prop="price">
          <el-input-number v-model="form.price" :min="0" />
        </el-form-item>
        <el-form-item label="面积" prop="area">
          <el-input-number v-model="form.area" :min="0" />
        </el-form-item>
        <el-form-item label="户型" prop="layout">
          <el-input v-model="form.layout" placeholder="如: 2室1厅1卫" />
        </el-form-item>
        <el-form-item label="城市" prop="city">
          <el-input v-model="form.city" />
        </el-form-item>
        <el-form-item label="行政区" prop="district">
          <el-input v-model="form.district" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" type="textarea" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" :rows="5" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">提交</el-button>
          <el-button @click="$router.back()">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createHouse, updateHouse, getHouseById } from '@/api/house'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)

const isEdit = ref(!!route.params.id)

const form = reactive({
  title: '',
  price: 0,
  area: 0,
  layout: '',
  city: '',
  district: '',
  address: '',
  description: ''
})

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  price: [{ required: true, message: '请输入租金', trigger: 'blur' }],
  address: [{ required: true, message: '请输入地址', trigger: 'blur' }]
}

const loadData = async () => {
  if (isEdit.value) {
    try {
      const res = await getHouseById(route.params.id)
      Object.assign(form, res.data)
    } catch (error) {
      console.error(error)
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await updateHouse({ ...form, id: route.params.id })
          ElMessage.success('更新成功')
        } else {
          await createHouse(form)
          ElMessage.success('创建成功')
        }
        router.push('/houses')
      } catch (error) {
        console.error(error)
      }
    }
  })
}

onMounted(() => {
  loadData()
})
</script>

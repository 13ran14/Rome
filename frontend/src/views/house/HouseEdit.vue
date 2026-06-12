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
        <el-form-item label="小区" prop="community">
          <el-input v-model="form.community" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" type="textarea" />
        </el-form-item>
        <el-form-item label="楼层">
          <el-input-number v-model="form.floor" :min="1" placeholder="所在楼层" />
          <span style="margin: 0 10px">/</span>
          <el-input-number v-model="form.totalFloor" :min="1" placeholder="总楼层" />
        </el-form-item>
        <el-form-item label="朝向">
          <el-select v-model="form.orientation" placeholder="请选择朝向">
            <el-option label="东" value="东" />
            <el-option label="南" value="南" />
            <el-option label="西" value="西" />
            <el-option label="北" value="北" />
            <el-option label="南北通透" value="南北通透" />
            <el-option label="东南" value="东南" />
            <el-option label="西南" value="西南" />
            <el-option label="东北" value="东北" />
            <el-option label="西北" value="西北" />
          </el-select>
        </el-form-item>
        <el-form-item label="装修">
          <el-select v-model="form.decoration" placeholder="请选择装修">
            <el-option label="毛坯" value="毛坯" />
            <el-option label="简装" value="简装" />
            <el-option label="精装" value="精装" />
            <el-option label="豪装" value="豪装" />
          </el-select>
        </el-form-item>
        <el-form-item label="电梯">
          <el-radio-group v-model="form.elevator">
            <el-radio :label="1">有电梯</el-radio>
            <el-radio :label="0">无电梯</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" :rows="5" />
        </el-form-item>
        
        <!-- 图片上传 -->
        <el-form-item label="房源图片">
          <el-upload
            action="#"
            list-type="picture-card"
            :auto-upload="false"
            :on-change="handleImageChange"
            :on-remove="handleImageRemove"
            :file-list="imageList"
            multiple
            accept="image/*"
          >
            <el-icon><Plus /></el-icon>
          </el-upload>
          <div style="color: #999; font-size: 12px; margin-top: 5px">
            支持多张图片，单张不超过10MB
          </div>
        </el-form-item>
        
        <!-- 已存在的图片（编辑时显示） -->
        <el-form-item label="已有图片" v-if="isEdit && existingImages.length > 0">
          <div class="existing-images">
            <div v-for="img in existingImages" :key="img.id" class="existing-image-item">
              <el-image :src="img.url" style="width: 100px; height: 100px" fit="cover" />
              <el-button type="danger" size="small" @click="removeExistingImage(img.id)">
                删除
              </el-button>
            </div>
          </div>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">提交</el-button>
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
import { Plus } from '@element-plus/icons-vue'
import { createHouse, updateHouse, getHouseById } from '@/api/house'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)
const submitting = ref(false)

const isEdit = ref(!!route.params.id)

const form = reactive({
  title: '',
  price: 0,
  area: 0,
  layout: '',
  city: '',
  district: '',
  community: '',
  address: '',
  floor: null,
  totalFloor: null,
  orientation: '',
  decoration: '',
  elevator: 0,
  description: ''
})

const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  price: [{ required: true, message: '请输入租金', trigger: 'blur' }],
  address: [{ required: true, message: '请输入地址', trigger: 'blur' }]
}

// 图片相关
const imageList = ref([]) // 新上传的图片
const existingImages = ref([]) // 已存在的图片（编辑时）
const deleteImageIds = ref([]) // 要删除的图片ID

const handleImageChange = (file, fileList) => {
  imageList.value = fileList
}

const handleImageRemove = (file, fileList) => {
  imageList.value = fileList
}

const removeExistingImage = (id) => {
  deleteImageIds.value.push(id)
  existingImages.value = existingImages.value.filter(img => img.id !== id)
}

const loadData = async () => {
  if (isEdit.value) {
    try {
      const res = await getHouseById(route.params.id)
      Object.assign(form, res.data)
      // 加载已有图片
      if (res.data.mediaList && res.data.mediaList.length > 0) {
        existingImages.value = res.data.mediaList
      }
    } catch (error) {
      console.error(error)
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitting.value = true
      try {
        // 构建 FormData - 展平 houseInfo 的所有字段
        const formData = new FormData()
        
        // 如果是编辑，添加 id
        if (isEdit.value) {
          formData.append('houseInfo.id', route.params.id)
        }
        
        // 添加房源信息的所有字段
        if (form.title) formData.append('houseInfo.title', form.title)
        if (form.price) formData.append('houseInfo.price', form.price)
        if (form.area) formData.append('houseInfo.area', form.area)
        if (form.layout) formData.append('houseInfo.layout', form.layout)
        if (form.city) formData.append('houseInfo.city', form.city)
        if (form.district) formData.append('houseInfo.district', form.district)
        if (form.community) formData.append('houseInfo.community', form.community)
        if (form.address) formData.append('houseInfo.address', form.address)
        if (form.floor) formData.append('houseInfo.floor', form.floor)
        if (form.totalFloor) formData.append('houseInfo.totalFloor', form.totalFloor)
        if (form.orientation) formData.append('houseInfo.orientation', form.orientation)
        if (form.decoration) formData.append('houseInfo.decoration', form.decoration)
        if (form.elevator !== null && form.elevator !== undefined) formData.append('houseInfo.elevator', form.elevator)
        if (form.description) formData.append('houseInfo.description', form.description)
        
        // 添加新图片
        imageList.value.forEach(file => {
          formData.append('images', file.raw)
        })
        
        // 添加要删除的图片ID（仅编辑时）
        if (isEdit.value && deleteImageIds.value.length > 0) {
          deleteImageIds.value.forEach(id => {
            formData.append('deleteImageIds', id)
          })
        }
        
        if (isEdit.value) {
          await updateHouse(formData)
          ElMessage.success('更新成功')
        } else {
          await createHouse(formData)
          ElMessage.success('创建成功')
        }
        router.push('/houses')
      } catch (error) {
        console.error(error)
      } finally {
        submitting.value = false
      }
    }
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.house-edit {
  padding: 20px;
}

.existing-images {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.existing-image-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 5px;
}
</style>

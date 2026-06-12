<template>
<template>
  <view class="house-detail-page" v-if="houseInfo">cd
    <!-- 房源图片轮播 -->
    <swiper class="detail-swiper" :indicator-dots="true" :autoplay="true" :interval="3000" :duration="500" circular>
      <swiper-item v-for="(img, index) in houseImages" :key="index">
        <image 
          class="detail-image" 
          :src="img.url || img" 
          mode="aspectFill"
        />
      </swiper-item>
    </swiper>

    <!-- 基本信息 -->
    <view class="info-section">
      <text class="title">{{ houseInfo.title }}</text>
      <view class="price-box">
        <text class="price">¥{{ houseInfo.price }}</text>
        <text class="unit">/月</text>
      </view>
      <view class="basic-info">
        <text>{{ houseInfo.layout }} | {{ houseInfo.area }}㎡ | {{ houseInfo.floor }}/{{ houseInfo.totalFloor }}层 | {{ houseInfo.orientation }}</text>
      </view>
      <view class="address">
        <text>{{ houseInfo.address }}</text>
      </view>
    </view>

    <!-- 房源描述 -->
    <view class="desc-section">
      <text class="section-title">房源描述</text>
      <text class="description">{{ houseInfo.description || '暂无描述' }}</text>
    </view>

    <!-- 配套设施 -->
    <view class="facility-section" v-if="houseInfo.facilities">
      <text class="section-title">配套设施</text>
      <view class="facilities">
        <text 
          v-for="(facility, index) in facilityList" 
          :key="index" 
          class="facility-tag"
        >
          {{ facility }}
        </text>
      </view>
    </view>

    <!-- 底部操作栏 -->
    <view class="bottom-bar">
      <button class="btn-share" @click="handleShare">
        <text>分享房源</text>
      </button>
      <button class="btn-edit" @click="handleEdit">
        <text>编辑房源</text>
      </button>
    </view>
  </view>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { getHouseDetail, generateShareCode } from '../../api/house'

const houseInfo = ref(null)

// 获取房源图片列表
const houseImages = computed(() => {
  if (houseInfo.value?.mediaList && houseInfo.value.mediaList.length > 0) {
    return houseInfo.value.mediaList
  }
  // 如果没有图片，则显示默认图片
  return [{ url: '/static/images/default-house.png' }]
})

const facilityList = computed(() => {
  if (!houseInfo.value?.facilities) return []
  return houseInfo.value.facilities.split(',').map(f => f.trim())
})

const loadDetail = async () => {
  const pages = getCurrentPages()
  const currentPage = pages[pages.length - 1]
  const id = currentPage.options.id

  if (!id) {
    uni.showToast({
      title: '参数错误',
      icon: 'none'
    })
    setTimeout(() => {
      uni.navigateBack()
    }, 1500)
    return
  }

  try {
    const res = await getHouseDetail(id)
    houseInfo.value = res.data
  } catch (error) {
    console.error('加载详情失败:', error)
    uni.showToast({
      title: '加载失败',
      icon: 'none'
    })
  }
}

const handleShare = async () => {
  try {
    const res = await generateShareCode(houseInfo.value.id)
    const code = res.data
    
    // 生成分享链接
    const shareLink = `https://your-domain.com/tenant/share/${code}`
    
    // 显示分享菜单
    uni.showActionSheet({
      itemList: ['复制链接'],
      success: () => {
        uni.setClipboardData({
          data: shareLink,
          success: () => {
            uni.showToast({
              title: '链接已复制',
              icon: 'success'
            })
          }
        })
      }
    })
  } catch (error) {
    console.error('分享失败:', error)
  }
}

const handleEdit = () => {
  // 跳转到编辑页面
  uni.navigateTo({
    url: `/pages/house/edit?id=${houseInfo.value.id}`
  })
}

onMounted(() => {
  loadDetail()
})
</script>

<style scoped>
.house-detail-page {
  min-height: 100vh;
  background-color: #f5f5f5;
  padding-bottom: 120rpx;
}

.detail-swiper {
  width: 100%;
  height: 500rpx;
}

.detail-image {
  width: 100%;
  height: 100%;
}

.info-section {
  background-color: #ffffff;
  padding: 30rpx;
  margin-bottom: 20rpx;
}

.title {
  font-size: 40rpx;
  font-weight: bold;
  display: block;
  margin-bottom: 20rpx;
}

.price-box {
  margin-bottom: 20rpx;
}

.price {
  font-size: 48rpx;
  color: #f56c6c;
  font-weight: bold;
}

.unit {
  font-size: 28rpx;
  color: #999999;
}

.basic-info,
.address {
  font-size: 28rpx;
  color: #666666;
  margin-bottom: 10rpx;
  display: block;
}

.desc-section,
.facility-section {
  background-color: #ffffff;
  padding: 30rpx;
  margin-bottom: 20rpx;
}

.section-title {
  font-size: 32rpx;
  font-weight: bold;
  display: block;
  margin-bottom: 20rpx;
}

.description {
  font-size: 28rpx;
  color: #666666;
  line-height: 1.8;
  display: block;
}

.facilities {
  display: flex;
  flex-wrap: wrap;
}

.facility-tag {
  padding: 10rpx 20rpx;
  background-color: #f5f5f5;
  border-radius: 10rpx;
  margin-right: 15rpx;
  margin-bottom: 15rpx;
  font-size: 26rpx;
  color: #666666;
}

.bottom-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  padding: 20rpx;
  background-color: #ffffff;
  box-shadow: 0 -2rpx 10rpx rgba(0, 0, 0, 0.1);
}

.btn-share,
.btn-edit {
  flex: 1;
  height: 80rpx;
  line-height: 80rpx;
  border-radius: 10rpx;
  font-size: 30rpx;
}

.btn-share {
  background-color: #f5f5f5;
  color: #333333;
  margin-right: 20rpx;
}

.btn-edit {
  background-color: #667eea;
  color: #ffffff;
}
</style>

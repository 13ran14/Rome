<template>
  <view class="profile-page">
    <!-- 用户信息卡片 -->
    <view class="user-card">
      <view class="avatar-box">
        <text class="avatar">{{ userInfo?.username?.charAt(0).toUpperCase() || 'U' }}</text>
      </view>
      <view class="user-info">
        <text class="username">{{ userInfo?.username || '未登录' }}</text>
        <text class="role">{{ getRoleText(userInfo?.role) }}</text>
      </view>
    </view>

    <!-- 功能菜单 -->
    <view class="menu-list">
      <view class="menu-item" @click="handleLogout">
        <text class="menu-icon">🚪</text>
        <text class="menu-text">退出登录</text>
        <text class="menu-arrow">›</text>
      </view>
    </view>

    <!-- 版本信息 -->
    <view class="version-info">
      <text>版本号：v1.0.0</text>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getUserInfo } from '../../api/auth'
import { useUserStore } from '../../stores/user'

const userStore = useUserStore()
const userInfo = ref(null)

const getRoleText = (role) => {
  const roleMap = {
    'ADMIN': '管理员',
    'LANDLORD': '房东',
    'TENANT': '租客'
  }
  return roleMap[role] || '未知角色'
}

const loadUserInfo = async () => {
  try {
    const res = await getUserInfo()
    userInfo.value = res.data
    userStore.setUserInfo(res.data)
  } catch (error) {
    console.error('获取用户信息失败:', error)
    // 如果获取失败，从store中读取
    userInfo.value = userStore.userInfo
  }
}

const handleLogout = () => {
  uni.showModal({
    title: '提示',
    content: '确定要退出登录吗？',
    success: (res) => {
      if (res.confirm) {
        userStore.logout()
        uni.reLaunch({
          url: '/pages/login/login'
        })
      }
    }
  })
}

onMounted(() => {
  loadUserInfo()
})
</script>

<style scoped>
.profile-page {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.user-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 60rpx 40rpx;
  display: flex;
  align-items: center;
  margin-bottom: 20rpx;
}

.avatar-box {
  width: 120rpx;
  height: 120rpx;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.3);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 30rpx;
}

.avatar {
  font-size: 60rpx;
  color: #ffffff;
  font-weight: bold;
}

.user-info {
  flex: 1;
}

.username {
  font-size: 36rpx;
  color: #ffffff;
  font-weight: bold;
  display: block;
  margin-bottom: 10rpx;
}

.role {
  font-size: 26rpx;
  color: rgba(255, 255, 255, 0.8);
  display: block;
}

.menu-list {
  background-color: #ffffff;
}

.menu-item {
  display: flex;
  align-items: center;
  padding: 30rpx;
  border-bottom: 1rpx solid #f5f5f5;
}

.menu-item:last-child {
  border-bottom: none;
}

.menu-icon {
  font-size: 40rpx;
  margin-right: 20rpx;
}

.menu-text {
  flex: 1;
  font-size: 30rpx;
  color: #333333;
}

.menu-arrow {
  font-size: 40rpx;
  color: #999999;
}

.version-info {
  text-align: center;
  padding: 40rpx;
  color: #999999;
  font-size: 24rpx;
}
</style>

<template>
  <view class="register-container">
    <view class="logo">
      <text class="logo-text">房源管理系统</text>
    </view>

    <view class="form">
      <view class="form-item">
        <input 
          v-model="registerForm.username" 
          class="input" 
          placeholder="请输入用户名"
          placeholder-class="placeholder"
        />
      </view>

      <view class="form-item">
        <input 
          v-model="registerForm.password" 
          class="input" 
          type="password"
          placeholder="请输入密码"
          placeholder-class="placeholder"
        />
      </view>

      <view class="form-item">
        <input 
          v-model="registerForm.confirmPassword" 
          class="input" 
          type="password"
          placeholder="请确认密码"
          placeholder-class="placeholder"
        />
      </view>

      <view class="form-item">
        <input 
          v-model="registerForm.phone" 
          class="input" 
          placeholder="请输入手机号（选填）"
          placeholder-class="placeholder"
        />
      </view>

      <button class="btn-register" @click="handleRegister" :loading="loading">
        注册
      </button>

      <view class="links">
        <text class="link" @click="goLogin">已有账号？去登录</text>
      </view>
    </view>
  </view>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { register } from '../../api/auth'

const loading = ref(false)

const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  phone: ''
})

const handleRegister = async () => {
  // 表单验证
  if (!registerForm.username || !registerForm.password) {
    uni.showToast({
      title: '请填写用户名和密码',
      icon: 'none'
    })
    return
  }

  if (registerForm.password !== registerForm.confirmPassword) {
    uni.showToast({
      title: '两次密码输入不一致',
      icon: 'none'
    })
    return
  }

  if (registerForm.password.length < 6) {
    uni.showToast({
      title: '密码长度不能少于6位',
      icon: 'none'
    })
    return
  }

  loading.value = true
  try {
    await register({
      username: registerForm.username,
      password: registerForm.password,
      phone: registerForm.phone
    })
    
    uni.showToast({
      title: '注册成功',
      icon: 'success'
    })

    setTimeout(() => {
      uni.navigateBack()
    }, 1500)
  } catch (error) {
    console.error('注册失败:', error)
  } finally {
    loading.value = false
  }
}

const goLogin = () => {
  uni.navigateBack()
}
</script>

<style scoped>
.register-container {
  padding: 40rpx;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.logo {
  text-align: center;
  padding: 80rpx 0;
}

.logo-text {
  font-size: 48rpx;
  font-weight: bold;
  color: #ffffff;
}

.form {
  background-color: #ffffff;
  border-radius: 20rpx;
  padding: 60rpx 40rpx;
}

.form-item {
  margin-bottom: 40rpx;
}

.input {
  height: 80rpx;
  border: 1px solid #e0e0e0;
  border-radius: 10rpx;
  padding: 0 20rpx;
  font-size: 28rpx;
}

.placeholder {
  color: #999999;
}

.btn-register {
  width: 100%;
  height: 80rpx;
  line-height: 80rpx;
  background-color: #667eea;
  color: #ffffff;
  border-radius: 10rpx;
  font-size: 32rpx;
  margin-top: 40rpx;
}

.links {
  text-align: center;
  margin-top: 30rpx;
}

.link {
  color: #667eea;
  font-size: 28rpx;
}
</style>

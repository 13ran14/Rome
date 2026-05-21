import request from '@/utils/request'

// 登录
export function login(data) {
  return request.post('/auth/login', data)
}

// 注册
export function register(data) {
  return request.post('/auth/register', data)
}

// 获取用户信息
export function getUserInfo() {
  return request.get('/auth/info')
}

// 更新用户信息
export function updateUserInfo(data) {
  return request.put('/auth/info', data)
}

// 修改密码
export function changePassword(oldPassword, newPassword) {
  return request.post('/auth/change-password', null, {
    params: { oldPassword, newPassword }
  })
}

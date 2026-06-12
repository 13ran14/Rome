import config from '../config/env'

// 创建请求实例
const request = {
  baseURL: config.baseURL,
  timeout: config.timeout,
  
  // GET请求
  get(url, params = {}) {
    return new Promise((resolve, reject) => {
      // 将参数拼接到URL上
      let queryString = ''
      if (Object.keys(params).length > 0) {
        queryString = '?' + Object.keys(params)
          .filter(key => params[key] !== null && params[key] !== undefined && params[key] !== '')
          .map(key => `${key}=${encodeURIComponent(params[key])}`)
          .join('&')
      }
      
      uni.request({
        url: this.baseURL + url + queryString,
        method: 'GET',
        header: {
          'Authorization': `Bearer ${uni.getStorageSync('token')}`
        },
        success: (res) => {
          if (res.statusCode === 200 && res.data.code === 200) {
            resolve(res.data)
          } else {
            uni.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(new Error(res.data.message || '请求失败'))
          }
        },
        fail: (error) => {
          uni.showToast({
            title: '网络错误',
            icon: 'none'
          })
          reject(error)
        }
      })
    })
  },
  
  // POST请求
  post(url, data = {}) {
    return new Promise((resolve, reject) => {
      uni.request({
        url: this.baseURL + url,
        method: 'POST',
        data: data,
        header: {
          'Authorization': `Bearer ${uni.getStorageSync('token')}`,
          'Content-Type': 'application/json'
        },
        success: (res) => {
          if (res.statusCode === 200 && res.data.code === 200) {
            resolve(res.data)
          } else {
            uni.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(new Error(res.data.message || '请求失败'))
          }
        },
        fail: (error) => {
          uni.showToast({
            title: '网络错误',
            icon: 'none'
          })
          reject(error)
        }
      })
    })
  },
  
  // PUT请求
  put(url, data = {}) {
    return new Promise((resolve, reject) => {
      uni.request({
        url: this.baseURL + url,
        method: 'PUT',
        data: data,
        header: {
          'Authorization': `Bearer ${uni.getStorageSync('token')}`,
          'Content-Type': 'application/json'
        },
        success: (res) => {
          if (res.statusCode === 200 && res.data.code === 200) {
            resolve(res.data)
          } else {
            uni.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(new Error(res.data.message || '请求失败'))
          }
        },
        fail: (error) => {
          uni.showToast({
            title: '网络错误',
            icon: 'none'
          })
          reject(error)
        }
      })
    })
  },
  
  // DELETE请求
  delete(url) {
    return new Promise((resolve, reject) => {
      uni.request({
        url: this.baseURL + url,
        method: 'DELETE',
        header: {
          'Authorization': `Bearer ${uni.getStorageSync('token')}`
        },
        success: (res) => {
          if (res.statusCode === 200 && res.data.code === 200) {
            resolve(res.data)
          } else {
            uni.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(new Error(res.data.message || '请求失败'))
          }
        },
        fail: (error) => {
          uni.showToast({
            title: '网络错误',
            icon: 'none'
          })
          reject(error)
        }
      })
    })
  }
}

export default request

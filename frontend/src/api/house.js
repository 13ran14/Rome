import request from '@/utils/request'

// 创建房源（带图片）
export function createHouse(formData) {
  return request.post('/house', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 更新房源（带图片）
export function updateHouse(formData) {
  return request.post('/house/update', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 删除房源
export function deleteHouse(id) {
  return request.delete(`/house/${id}`)
}

// 获取房源详情
export function getHouseById(id) {
  return request.get(`/house/${id}`)
}

// 分页查询房源
export function pageHouse(params) {
  return request.get('/house/page', { params })
}

// 上下架房源
export function updateHouseStatus(id, status) {
  return request.post(`/house/${id}/status`, null, { params: { status } })
}

// 生成分享码
export function generateShareCode(id) {
  return request.post(`/house/${id}/share`)
}

// 导出房源数据
export function exportHouses(params) {
  return request.get('/house/export', {
    params,
    responseType: 'blob' // 重要：接收二进制文件流
  })
}

// 导入房源数据
export function importHouses(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/house/import', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

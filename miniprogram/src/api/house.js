import request from '../utils/request'

// 分页查询房源列表
export function pageHouse(params) {
  return request.get('/house/page', params)
}

// 获取房源详情（包含图片）
export function getHouseDetail(id) {
  return request.get(`/house/${id}`)
}

// 新增房源（带图片）
export function addHouse(formData) {
  return request.post('/house', formData, {
    header: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 更新房源（带图片）
export function updateHouse(formData) {
  return request.put('/house', formData, {
    header: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

// 删除房源
export function deleteHouse(id) {
  return request.delete(`/house/${id}`)
}

// 上架/下架房源
export function updateHouseStatus(id, status) {
  return request.post(`/house/${id}/status`, { status })
}

// 生成分享码
export function generateShareCode(id) {
  return request.post(`/house/${id}/share`)
}

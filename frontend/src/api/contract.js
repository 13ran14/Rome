import request from '@/utils/request'

// 创建合同
export function createContract(data) {
  return request.post('/contract', data)
}

// 更新合同
export function updateContract(data) {
  return request.put('/contract', data)
}

// 删除合同
export function deleteContract(id) {
  return request.delete(`/contract/${id}`)
}

// 获取合同详情
export function getContractById(id) {
  return request.get(`/contract/${id}`)
}

// 分页查询合同
export function pageContract(params) {
  return request.get('/contract/page', { params })
}

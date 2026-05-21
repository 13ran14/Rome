import request from '../utils/request'

// 分页查询合同列表
export function pageContract(params) {
  return request.get('/contract/page', params)
}

// 获取合同详情
export function getContractDetail(id) {
  return request.get(`/contract/${id}`)
}

// 新增合同
export function addContract(data) {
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

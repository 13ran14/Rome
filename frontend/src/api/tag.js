import request from '@/utils/request'

// 创建标签
export function createTag(data) {
  return request.post('/tag', data)
}

// 更新标签
export function updateTag(data) {
  return request.put('/tag', data)
}

// 删除标签
export function deleteTag(id) {
  return request.delete(`/tag/${id}`)
}

// 获取所有启用的标签
export function listEnabledTags() {
  return request.get('/tag/enabled')
}

// 获取所有标签
export function listAllTags() {
  return request.get('/tag/list')
}

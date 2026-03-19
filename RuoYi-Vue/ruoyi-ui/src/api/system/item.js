import request from '@/utils/request'

// 查询服务项目列表
export function listItem(query) {
  return request({
    url: '/services/item/list',
    method: 'get',
    params: query
  })
}

// 查询服务项目详细
export function getItem(id) {
  return request({
    url: '/services/item/' + id,
    method: 'get'
  })
}

// 新增服务项目
export function addItem(data) {
  return request({
    url: '/services/item',
    method: 'post',
    data: data
  })
}

// 修改服务项目
export function updateItem(data) {
  return request({
    url: '/services/item',
    method: 'put',
    data: data
  })
}

// 删除服务项目
export function delItem(id) {
  return request({
    url: '/services/item/' + id,
    method: 'delete'
  })
}

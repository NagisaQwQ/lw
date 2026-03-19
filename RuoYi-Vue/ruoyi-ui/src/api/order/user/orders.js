import request from '@/utils/request'

// 查询订单列表
export function listOrders(query) {
  return request({
    url: '/order/user/list',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrders(id) {
  return request({
    url: '/order/user/' + id,
    method: 'get'
  })
}

// 完成订单 
export function finishOrders(data) {
  return request({
    url: '/order/user/finish',
    method: 'post',
    data: data
  })
}

// 接受订单
export function confirmOrders(data) {
  return request({
    url: '/order/user/confirm',
    method: 'post',
    data: data
  })
}


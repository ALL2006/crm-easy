import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

export function getUserInfo() {
  return request({
    url: '/auth/user-info',
    method: 'get'
  })
}

export function getCustomerPage(params) {
  return request({
    url: '/customer/page',
    method: 'get',
    params
  })
}

export function getCustomerById(id) {
  return request({
    url: '/customer/' + id,
    method: 'get'
  })
}

export function saveCustomer(data) {
  return request({
    url: '/customer',
    method: data.customerId ? 'put' : 'post',
    data
  })
}

export function deleteCustomer(id) {
  return request({
    url: '/customer/' + id,
    method: 'delete'
  })
}

export function getFollowPage(params) {
  return request({
    url: '/follow/page',
    method: 'get',
    params
  })
}

export function getMyFollowPage(params) {
  return request({
    url: '/follow/my-page',
    method: 'get',
    params
  })
}

export function saveFollowRecord(data) {
  return request({
    url: '/follow',
    method: 'post',
    data
  })
}

export function deleteFollowRecord(id) {
  return request({
    url: '/follow/' + id,
    method: 'delete'
  })
}

export function getOverview() {
  return request({
    url: '/statistics/overview',
    method: 'get'
  })
}

export function getCustomerTypeDistribution() {
  return request({
    url: '/statistics/customer-type',
    method: 'get'
  })
}

export function getSourceChannelDistribution() {
  return request({
    url: '/statistics/source-channel',
    method: 'get'
  })
}

export function getFollowStatusDistribution() {
  return request({
    url: '/statistics/follow-status',
    method: 'get'
  })
}

export function getSalesFunnelData() {
  return request({
    url: '/statistics/sales-funnel',
    method: 'get'
  })
}

export function getCustomerProfile(customerId) {
  return request({
    url: '/statistics/customer-profile/' + customerId,
    method: 'get'
  })
}

export function getTodayReminders() {
  return request({
    url: '/statistics/today-reminders',
    method: 'get'
  })
}

export function getOverdueReminders() {
  return request({
    url: '/statistics/overdue-reminders',
    method: 'get'
  })
}

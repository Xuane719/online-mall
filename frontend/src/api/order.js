import request from './request'

export const orderApi = {
  create(data) {
    return request.post('/api/order', data)
  },
  list(params) {
    return request.get('/api/order/list', { params })
  },
  detail(id) {
    return request.get(`/api/order/${id}`)
  },
  cancel(id) {
    return request.put(`/api/order/${id}/cancel`)
  },
  pay(id) {
    return request.put(`/api/order/${id}/pay`)
  },
  delete(id) {
    return request.delete(`/api/order/${id}`)
  }
}

import request from './request'

export const productApi = {
  list(params) {
    return request.get('/api/product/list', { params })
  },
  detail(id) {
    return request.get(`/api/product/${id}`)
  },
  categories() {
    return request.get('/api/product/categories')
  }
}

import request from './request'

export const userApi = {
  register(data) {
    return request.post('/api/user/register', data)
  },
  login(data) {
    return request.post('/api/user/login', data)
  }
}

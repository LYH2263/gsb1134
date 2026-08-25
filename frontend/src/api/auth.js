import api from './request'

export const login = (username, password) => {
  return api.post('/auth/login', { username, password })
}

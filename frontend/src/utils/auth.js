const TOKEN_KEY = 'token'
const USERNAME_KEY = 'username'

export function getToken() {
  return localStorage.getItem(TOKEN_KEY)
}

export function setToken(token) {
  localStorage.setItem(TOKEN_KEY, token)
}

export function removeToken() {
  localStorage.removeItem(TOKEN_KEY)
  localStorage.removeItem(USERNAME_KEY)
}

export function setUsername(username) {
  localStorage.setItem(USERNAME_KEY, username)
}

// 按用户隔离的购物车
export function getCartKey() {
  const username = localStorage.getItem(USERNAME_KEY) || 'guest'
  return 'cart_' + username
}

export function getCart() {
  return JSON.parse(localStorage.getItem(getCartKey()) || '[]')
}

export function setCart(cart) {
  localStorage.setItem(getCartKey(), JSON.stringify(cart))
}

// --- New functions needed by the target design ---

export function getUser() {
  const username = localStorage.getItem(USERNAME_KEY)
  return username ? { username } : null
}

export function setUser(user) {
  if (user && user.username) {
    localStorage.setItem(USERNAME_KEY, user.username)
  }
}

export function removeUser() {
  localStorage.removeItem(USERNAME_KEY)
}

export function isLoggedIn() {
  return !!getToken()
}

export function logout() {
  removeToken()
  removeUser()
}

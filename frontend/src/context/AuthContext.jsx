import { createContext, useMemo, useState } from 'react'
import client from '../api/client'

export const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => JSON.parse(localStorage.getItem('authUser') || 'null'))

  const login = async (username, password) => {
    const { data } = await client.post('/auth/login', { username, password })
    localStorage.setItem('token', data.token)
    localStorage.setItem('authUser', JSON.stringify(data))
    setUser(data)
  }

  const logout = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('authUser')
    setUser(null)
  }

  const value = useMemo(() => ({ user, login, logout }), [user])
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

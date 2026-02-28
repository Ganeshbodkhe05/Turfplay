import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import useAuth from '../../context/hooks/useAuth'

export default function LoginPage() {
  const navigate = useNavigate()
  const { login } = useAuth()
  const [form, setForm] = useState({ username: '', password: '' })

  const submit = async (e) => {
    e.preventDefault()
    await login(form.username, form.password)
    navigate('/dashboard')
  }

  return (
    <form onSubmit={submit} className="max-w-md mx-auto mt-20 bg-slate-900 p-6 rounded">
      <h2 className="text-2xl mb-4">Login</h2>
      <input className="w-full mb-3 p-2 bg-slate-800" placeholder="Username" onChange={e => setForm({ ...form, username: e.target.value })} />
      <input type="password" className="w-full mb-3 p-2 bg-slate-800" placeholder="Password" onChange={e => setForm({ ...form, password: e.target.value })} />
      <button className="w-full bg-turf py-2 rounded">Sign In</button>
    </form>
  )
}

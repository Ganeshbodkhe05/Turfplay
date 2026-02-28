import { useState } from 'react'
import client from '../../api/client'

export default function RegisterPage() {
  const [ok, setOk] = useState(false)
  const [form, setForm] = useState({ username: '', name: '', email: '', password: '' })

  const submit = async (e) => {
    e.preventDefault()
    await client.post('/auth/register', form)
    setOk(true)
  }

  return (
    <form onSubmit={submit} className="max-w-md mx-auto mt-20 bg-slate-900 p-6 rounded">
      <h2 className="text-2xl mb-4">Register</h2>
      {ok && <p className="text-turfLight">Registered successfully. Please login.</p>}
      {['username', 'name', 'email', 'password'].map((field) => (
        <input key={field} type={field === 'password' ? 'password' : 'text'} className="w-full mb-3 p-2 bg-slate-800" placeholder={field}
               onChange={e => setForm({ ...form, [field]: e.target.value })} />
      ))}
      <button className="w-full bg-turf py-2 rounded">Create Account</button>
    </form>
  )
}

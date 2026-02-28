import { useState } from 'react'
import client from '../../api/client'

export default function ForgotPasswordPage() {
  const [email, setEmail] = useState('')
  const [done, setDone] = useState(false)

  const submit = async (e) => {
    e.preventDefault()
    await client.post('/auth/forgot-password', { email })
    setDone(true)
  }

  return (
    <form onSubmit={submit} className="max-w-md mx-auto mt-20 bg-slate-900 p-6 rounded">
      <h2 className="text-2xl mb-4">Forgot Password</h2>
      {done && <p className="text-turfLight">If account exists, reset instructions generated.</p>}
      <input className="w-full mb-3 p-2 bg-slate-800" placeholder="Email" onChange={e => setEmail(e.target.value)} />
      <button className="w-full bg-turf py-2 rounded">Send Reset Link</button>
    </form>
  )
}

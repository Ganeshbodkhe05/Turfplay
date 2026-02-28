import { Link } from 'react-router-dom'

export default function HomePage() {
  return (
    <div className="min-h-screen p-8">
      <h1 className="text-4xl font-bold text-turf">TurfDay</h1>
      <p className="mt-3 max-w-xl text-slate-300">Book nearby turfs, manage slots, and run sports operations with INR-first payments.</p>
      <div className="mt-6 flex gap-3">
        <Link className="bg-turf px-4 py-2 rounded" to="/login">Login</Link>
        <Link className="border border-turf px-4 py-2 rounded" to="/register">Register</Link>
      </div>
    </div>
  )
}

import { useEffect, useState } from 'react'
import client from '../../api/client'

export default function UserDashboard() {
  const [bookings, setBookings] = useState([])
  useEffect(() => { client.get('/bookings/user').then(r => setBookings(r.data)).catch(() => {}) }, [])
  return <div className="p-6">My bookings: {bookings.length}</div>
}

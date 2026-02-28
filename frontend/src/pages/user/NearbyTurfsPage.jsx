import { useState } from 'react'
import client from '../../api/client'

export default function NearbyTurfsPage() {
  const [turfs, setTurfs] = useState([])

  const fetchNearby = () => {
    navigator.geolocation.getCurrentPosition(async ({ coords }) => {
      const { data } = await client.get(`/turfs/nearby?lat=${coords.latitude}&lng=${coords.longitude}`)
      setTurfs(data)
    })
  }

  return (
    <div className="p-6">
      <button className="bg-turf px-4 py-2 rounded" onClick={fetchNearby}>Find Nearby Turfs</button>
      <ul className="mt-4 space-y-2">{turfs.map(t => <li key={t.id}>{t.name} - ₹{t.priceInINR}</li>)}</ul>
    </div>
  )
}

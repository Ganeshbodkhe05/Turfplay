import { QRCodeSVG } from 'qrcode.react'

export default function QRCodePayment({ amountInINR }) {
  const value = `upi://pay?pa=turfday@upi&pn=TurfDay&am=${amountInINR}&cu=INR`
  return (
    <div className="rounded-xl bg-slate-800 p-4 inline-flex flex-col items-center gap-2">
      <p className="text-turfLight">Scan & Pay ₹{amountInINR}</p>
      <QRCodeSVG value={value} size={180} />
    </div>
  )
}

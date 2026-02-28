import QRCodePayment from '../../components/QRCodePayment'

export default function BookingPage() {
  return (
    <div className="p-6 space-y-3">
      <h2 className="text-2xl">Book Slot</h2>
      <p>Payment modes: UPI / QR / Pay at Turf (₹ INR)</p>
      <QRCodePayment amountInINR={799} />
    </div>
  )
}

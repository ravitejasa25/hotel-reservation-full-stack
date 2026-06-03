import { useLocation, useNavigate } from "react-router-dom"
import { useState, useContext } from "react"

import api from "../services/api"

function Booking() {

  const location = useLocation()
  const navigate = useNavigate()

  const room = location.state

  console.log(room);

  const [name, setName] = useState("")
  const [email, setEmail] = useState("")

 async function handleBooking(e) {

    e.preventDefault()

    const bookingData = {
  customerName: name,
  customerEmail: email,
  roomId: room.id
}

try {

  await api.post("/reservations", bookingData)

  alert("Reservation Confirmed!")

  navigate("/reservations")

}
catch(error) {

  console.error(error)

  alert("Booking Failed")

}}

  return (
    <div className="min-h-screen bg-gray-100 p-10">

      <div className="max-w-xl mx-auto bg-white p-8 rounded-2xl shadow-lg">

        <h1 className="text-4xl font-bold mb-6">
          Book Room
        </h1>

        <img
          src="https://images.unsplash.com/photo-1566073771259-6a8506099945"
          alt="room"
          className="rounded-xl mb-6"
        />

        <h2 className="text-2xl font-bold">
          {room.category}
        </h2>

        <p className="mt-2">
          Room Number: {room.roomNumber}
        </p>

        <p className="text-green-600 font-bold text-xl mt-2">
          ₹{room.price}
        </p>

        <form
          onSubmit={handleBooking}
          className="mt-8"
        >

          <input
            type="text"
            placeholder="Enter Your Name"
            value={name}
            onChange={(e) => setName(e.target.value)}
            className="w-full border p-3 rounded-lg mb-4"
            required
          />

          <input
            type="email"
            placeholder="Enter Email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            className="w-full border p-3 rounded-lg mb-4"
            required
          />

          <button
            type="submit"
            className="bg-blue-700 text-white px-6 py-3 rounded-lg w-full hover:bg-blue-800"
          >
            Confirm Booking
          </button>

        </form>

      </div>

    </div>
  )
}

export default Booking
import { useNavigate } from "react-router-dom"

function RoomCard({ room }) {

  const navigate = useNavigate()

  function handleBooking() {
    navigate("/booking", {
      state: room
    })
  }

  return (
    <div className="bg-white rounded-2xl shadow-lg p-5 hover:scale-105 transition">

      <img
        src="https://images.unsplash.com/photo-1566073771259-6a8506099945"
        alt="room"
        className="rounded-xl h-48 w-full object-cover"
      />

      <h2 className="text-2xl font-bold mt-4">
        {room.category}
      </h2>

      <p className="text-gray-600 mt-2">
        Room No: {room.roomNumber}
      </p>

      <p className="text-green-600 font-bold text-xl mt-2">
        ₹{room.price}
      </p>

      <button
        onClick={handleBooking}
        className="bg-blue-700 text-white px-4 py-2 rounded-lg mt-4 w-full hover:bg-blue-800"
      >
        Book Now
      </button>

    </div>
  )
}

export default RoomCard
function Navbar() {
  return (
    <nav className="bg-blue-700 text-white p-4 flex justify-between items-center">

      <h1 className="text-2xl font-bold">
        HotelBooking
      </h1>

      <ul className="flex gap-8 text-lg">
        <li className="cursor-pointer hover:text-gray-200">
          Home
        </li>

        <li className="cursor-pointer hover:text-gray-200">
          Rooms
        </li>

        <li className="cursor-pointer hover:text-gray-200">
          Reservations
        </li>
      </ul>

    </nav>
  )
}

export default Navbar
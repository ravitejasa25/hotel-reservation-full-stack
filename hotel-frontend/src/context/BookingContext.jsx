import { createContext, useState } from "react"

export const BookingContext = createContext()

function BookingProvider({ children }) {

  const [reservations, setReservations] = useState([])

  function addReservation(data) {
    setReservations([...reservations, data])
  }

  return (
    <BookingContext.Provider
      value={{
        reservations,
        addReservation
      }}
    >
      {children}
    </BookingContext.Provider>
  )
}

export default BookingProvider
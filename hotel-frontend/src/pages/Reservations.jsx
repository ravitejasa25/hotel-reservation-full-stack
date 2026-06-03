import { useEffect, useState } from "react";
import api from "../services/api";

function Reservations() {
  const [reservations, setReservations] = useState([]);

  useEffect(() => {
    api.get("/reservations")
      .then((response) => {
        setReservations(response.data);
      })
      .catch((error) => {
        console.error(error);
      });
  }, []);

  return (
    <div className="min-h-screen bg-gray-100 p-10">
      <h1 className="text-4xl font-bold mb-10 text-center">
        Reservations
      </h1>

      <div className="grid gap-6">
        {reservations.map((res) => (
          <div
            key={res.id}
            className="bg-white p-6 rounded-xl shadow"
          >
            <h2 className="text-2xl font-bold">
              {res.customerName}
            </h2>

            <p>Email: {res.customerEmail}</p>

            <p>
              Room Number: {res.room.roomNumber}
            </p>

            <p>
              Category: {res.room.category}
            </p>

            <p>
              Price: ₹{res.room.price}
            </p>
          </div>
        ))}
      </div>
    </div>
  );
}

export default Reservations;
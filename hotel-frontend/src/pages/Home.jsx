import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

function Home() {
  const [rooms, setRooms] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    api
      .get("/rooms")
      .then((response) => {
        setRooms(response.data);
      })
      .catch((error) => {
        console.error(error);
      });
  }, []);

  return (
    <div style={{ padding: "20px" }}>
      <h1>Available Rooms</h1>

      {rooms.map((room) => (
        <div
          key={room.id}
          style={{
            border: "1px solid #ccc",
            padding: "15px",
            marginBottom: "15px",
            borderRadius: "8px",
          }}
        >
          <h3>Room Number: {room.roomNumber}</h3>

          <p>
            <strong>Category:</strong> {room.category}
          </p>

          <p>
            <strong>Price:</strong> ₹{room.price}
          </p>

          <p>
            <strong>Status:</strong>{" "}
            {room.available ? "Available" : "Booked"}
          </p>

          {room.available && (
            <button
              onClick={() =>
                navigate("/booking", {
                  state: room,
                })
              }
              style={{
                padding: "10px 20px",
                backgroundColor: "green",
                color: "white",
                border: "none",
                borderRadius: "5px",
                cursor: "pointer",
              }}
            >
              Book Now
            </button>
          )}
        </div>
      ))}
    </div>
  );
}

export default Home;
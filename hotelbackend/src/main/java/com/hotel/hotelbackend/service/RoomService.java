package com.hotel.hotelbackend.service;

import com.hotel.hotelbackend.entity.Room;
import com.hotel.hotelbackend.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }
    public Room updateRoom(Long id, Room updatedRoom) {
        Room room = roomRepository.findById(id).orElse(null);

        if (room != null) {
            room.setRoomNumber(updatedRoom.getRoomNumber());
            room.setCategory(updatedRoom.getCategory());
            room.setPrice(updatedRoom.getPrice());
            room.setAvailable(updatedRoom.isAvailable());

            return roomRepository.save(room);
        }

        return null;
    }
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailableTrue();
    }
    public List<Room> getRoomsByCategory(String category) {
        return roomRepository.findByCategory(category);
    }


    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }
}
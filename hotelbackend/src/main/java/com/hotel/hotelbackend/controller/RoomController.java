package com.hotel.hotelbackend.controller;

import com.hotel.hotelbackend.entity.Room;
import com.hotel.hotelbackend.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }


    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return roomService.addRoom(room);
    }
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id,
                           @RequestBody Room room) {
        return roomService.updateRoom(id, room);
    }
    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
    }
    @GetMapping("/available")
    public List<Room> getAvailableRooms() {
        return roomService.getAvailableRooms();
    }
    @GetMapping("/category/{category}")
    public List<Room> getRoomsByCategory(
            @PathVariable String category) {

        return roomService.getRoomsByCategory(category);
    }
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }
    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }
}

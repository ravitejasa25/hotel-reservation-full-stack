package com.hotel.hotelbackend.repository;

import com.hotel.hotelbackend.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailableTrue();
    List<Room> findByCategory(String category);
}
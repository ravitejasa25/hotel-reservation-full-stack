package com.hotel.hotelbackend.service;

import com.hotel.hotelbackend.dto.AdminDashboardResponse;
import com.hotel.hotelbackend.repository.ReservationRepository;
import com.hotel.hotelbackend.repository.RoomRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;

    public AdminService(RoomRepository roomRepository,
                        ReservationRepository reservationRepository) {
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
    }

    public AdminDashboardResponse getDashboardData() {

        long totalRooms = roomRepository.count();

        long availableRooms =
                roomRepository.findAll()
                        .stream()
                        .filter(room -> room.isAvailable())
                        .count();

        long bookedRooms = totalRooms - availableRooms;

        long totalReservations =
                reservationRepository.count();

        return new AdminDashboardResponse(
                totalRooms,
                availableRooms,
                bookedRooms,
                totalReservations
        );
    }
}
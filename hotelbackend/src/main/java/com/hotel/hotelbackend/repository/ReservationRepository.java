package com.hotel.hotelbackend.repository;

import com.hotel.hotelbackend.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
package com.hotel.hotelbackend.controller;

import com.hotel.hotelbackend.entity.Reservation;
import com.hotel.hotelbackend.service.ReservationService;
import org.springframework.web.bind.annotation.*;
import com.hotel.hotelbackend.dto.ReservationRequest;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public Reservation addReservation(
            @RequestBody ReservationRequest request) {

        return reservationService.createReservation(
                request.getRoomId(),
                request.getCustomerName(),
                request.getCustomerEmail()
        );
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @DeleteMapping("/{id}")
    public void cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
    }
}
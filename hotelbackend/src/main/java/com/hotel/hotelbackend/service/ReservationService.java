package com.hotel.hotelbackend.service;

import com.hotel.hotelbackend.entity.Reservation;
import com.hotel.hotelbackend.entity.Room;
import com.hotel.hotelbackend.repository.ReservationRepository;
import com.hotel.hotelbackend.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              RoomRepository roomRepository) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Reservation createReservation(Long roomId,
                                         String customerName,
                                         String customerEmail) {

        Room room = roomRepository.findById(roomId).orElse(null);

        if (room == null) {
            return null;
        }

        if (!room.isAvailable()) {
            return null;
        }

        Reservation reservation = new Reservation(
                customerName,
                customerEmail,
                room
        );

        room.setAvailable(false);
        roomRepository.save(room);

        return reservationRepository.save(reservation);
    }
    public void cancelReservation(Long reservationId) {

        Reservation reservation =
                reservationRepository.findById(reservationId).orElse(null);

        if (reservation == null) {
            return;
        }

        Room room = reservation.getRoom();

        room.setAvailable(true);
        roomRepository.save(room);

        reservationRepository.delete(reservation);
    }
}
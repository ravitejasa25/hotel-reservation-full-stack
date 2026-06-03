package com.hotel.hotelbackend.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private String customerEmail;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    public Reservation() {
    }

    public Reservation(String customerName,
                       String customerEmail,
                       Room room) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.room = room;
    }
}
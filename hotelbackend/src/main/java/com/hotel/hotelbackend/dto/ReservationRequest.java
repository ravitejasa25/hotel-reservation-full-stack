package com.hotel.hotelbackend.dto;

public class ReservationRequest {

    private String customerName;
    private String customerEmail;
    private Long roomId;

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public Long getRoomId() {
        return roomId;
    }
}
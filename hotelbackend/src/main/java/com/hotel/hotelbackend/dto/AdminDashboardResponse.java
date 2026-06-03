package com.hotel.hotelbackend.dto;

public class AdminDashboardResponse {

    private long totalRooms;
    private long availableRooms;
    private long bookedRooms;
    private long totalReservations;

    public AdminDashboardResponse(long totalRooms,
                                  long availableRooms,
                                  long bookedRooms,
                                  long totalReservations) {
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.bookedRooms = bookedRooms;
        this.totalReservations = totalReservations;
    }

    public long getTotalRooms() {
        return totalRooms;
    }

    public long getAvailableRooms() {
        return availableRooms;
    }

    public long getBookedRooms() {
        return bookedRooms;
    }

    public long getTotalReservations() {
        return totalReservations;
    }
}
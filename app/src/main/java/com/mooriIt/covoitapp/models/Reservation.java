package com.mooriIt.covoitapp.models;

public class Reservation {
    public String reservationId;
    public String rideId;
    public String passengerId;
    public String status; // "pending", "confirmed", "cancelled"
    public long timestamp;

    public Reservation() {
    }

    public Reservation(String reservationId, String rideId, String passengerId, String status, long timestamp) {
        this.reservationId = reservationId;
        this.rideId = rideId;
        this.passengerId = passengerId;
        this.status = status;
        this.timestamp = timestamp;
    }
}

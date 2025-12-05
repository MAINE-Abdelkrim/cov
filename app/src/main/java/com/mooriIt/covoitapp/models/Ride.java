package com.mooriIt.covoitapp.models;

public class Ride {
    public String rideId;
    public String driverId;
    public String departureCity;
    public double departureLat;
    public double departureLon;
    public String arrivalCity;
    public double arrivalLat;
    public double arrivalLon;
    public String date;
    public String time;
    public double price;
    public int seatsTotal;
    public int seatsAvailable;
    public long createdTimestamp;

    // Driver info snapshot
    public String driverName;
    public String driverPhotoUrl;

    public Ride() {
    }

    public Ride(String rideId, String driverId, String departureCity, double departureLat, double departureLon,
                String arrivalCity, double arrivalLat, double arrivalLon, String date, String time,
                double price, int seatsTotal, long createdTimestamp, String driverName, String driverPhotoUrl) {
        this.rideId = rideId;
        this.driverId = driverId;
        this.departureCity = departureCity;
        this.departureLat = departureLat;
        this.departureLon = departureLon;
        this.arrivalCity = arrivalCity;
        this.arrivalLat = arrivalLat;
        this.arrivalLon = arrivalLon;
        this.date = date;
        this.time = time;
        this.price = price;
        this.seatsTotal = seatsTotal;
        this.seatsAvailable = seatsTotal;
        this.createdTimestamp = createdTimestamp;
        this.driverName = driverName;
        this.driverPhotoUrl = driverPhotoUrl;
    }
}

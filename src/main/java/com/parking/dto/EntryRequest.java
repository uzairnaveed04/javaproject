package com.parking.dto;

public class EntryRequest {
    private String carNumber;
    private String driverName;

    public EntryRequest() {
    }

    public EntryRequest(String carNumber, String driverName) {
        this.carNumber = carNumber;
        this.driverName = driverName;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
}
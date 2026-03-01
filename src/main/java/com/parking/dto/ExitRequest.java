package com.parking.dto;

public class ExitRequest {
    private String carNumber;

    public ExitRequest() {
    }

    public ExitRequest(String carNumber) {
        this.carNumber = carNumber;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }
}
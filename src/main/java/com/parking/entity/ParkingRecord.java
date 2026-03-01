package com.parking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ParkingRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String carNumber;

    private String driverName;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;
    @ManyToOne
    @JoinColumn(name = "slot_id", nullable = false)
    private ParkingSlot slot;

    public ParkingRecord() {
    }

    public ParkingRecord(Long id, String carNumber, String driverName, LocalDateTime entryTime, LocalDateTime exitTime, ParkingSlot slot) {
        this.id = id;
        this.carNumber = carNumber;
        this.driverName = driverName;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.slot = slot;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public void setSlot(ParkingSlot slot) {
        this.slot = slot;
    }
}
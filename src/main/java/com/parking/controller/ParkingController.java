package com.parking.controller;

import com.parking.dto.EntryRequest;
import com.parking.dto.ExitRequest;
import com.parking.entity.ParkingRecord;
import com.parking.entity.ParkingSlot;
import com.parking.repository.ParkingSlotRepository;
import com.parking.service.ParkingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;
    private final ParkingSlotRepository slotRepository;

    public ParkingController(ParkingService parkingService, ParkingSlotRepository slotRepository) {
        this.parkingService = parkingService;
        this.slotRepository = slotRepository;
    }

    // ---------------- VEHICLE ENTRY ----------------
    @PostMapping("/entry")
    public ResponseEntity<?> entry(@RequestBody EntryRequest request) {
        try {
            String result = parkingService.vehicleEntry(request);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // ---------------- VEHICLE EXIT ----------------
    @PostMapping("/exit")
    public ResponseEntity<?> exit(@RequestBody ExitRequest request) {
        try {
            String result = parkingService.vehicleExit(request);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // ---------------- GET ALL PARKING SLOTS ----------------
    @GetMapping("/slots")
    public ResponseEntity<List<ParkingSlot>> getSlots() {
        List<ParkingSlot> slots = slotRepository.findAll();
        return ResponseEntity.ok(slots);
    }

    @GetMapping("/history")
    public List<ParkingRecord> parkingHistory() {
        return parkingService.getParkingHistory();
    }
}
package com.parking.service;

import com.parking.dto.EntryRequest;
import com.parking.dto.ExitRequest;
import com.parking.entity.ParkingRecord;
import com.parking.entity.ParkingSlot;
import com.parking.entity.SlotStatus;
import com.parking.repository.ParkingRecordRepository;
import com.parking.repository.ParkingSlotRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import com.parking.kafka.ParkingProducer;


@Service
public class ParkingService {

    private final ParkingSlotRepository slotRepository;
    private final ParkingRecordRepository recordRepository;
    private final ParkingProducer parkingProducer;

    public ParkingService(ParkingSlotRepository slotRepository,
                          ParkingRecordRepository recordRepository,
                          ParkingProducer parkingProducer) {
        this.slotRepository = slotRepository;
        this.recordRepository = recordRepository;
        this.parkingProducer = parkingProducer;
    }

    // ---------------- VEHICLE ENTRY ----------------
    public String vehicleEntry(EntryRequest request) {
        // Find first available slot
        ParkingSlot slot = slotRepository
                .findFirstByStatus(SlotStatus.AVAILABLE)
                .orElseThrow(() -> new RuntimeException("No available slots"));

        // Mark slot as occupied
        slot.setStatus(SlotStatus.OCCUPIED);
        slotRepository.save(slot);

        // Create parking record
        ParkingRecord record = new ParkingRecord();
        record.setCarNumber(request.getCarNumber());
        record.setDriverName(request.getDriverName());
        record.setEntryTime(LocalDateTime.now());
        record.setSlot(slot);
        recordRepository.save(record);
        parkingProducer.sendEntryEvent("Vehicle Entered: " + request.getCarNumber());
        return "Vehicle parked in slot " + slot.getId();
    }

    // ---------------- VEHICLE EXIT ----------------
    public String vehicleExit(ExitRequest request) {

        // Fetch latest active record for this car number
        ParkingRecord record = recordRepository
                .findTopByCarNumberAndExitTimeIsNullOrderByEntryTimeDesc(request.getCarNumber())
                .orElseThrow(() -> new RuntimeException("Vehicle with number " + request.getCarNumber() + " not found"));

        LocalDateTime exitTime = LocalDateTime.now();
        record.setExitTime(exitTime);

        Duration duration = Duration.between(record.getEntryTime(), exitTime);

        // Free the parking slot
        ParkingSlot slot = record.getSlot();
        slot.setStatus(SlotStatus.AVAILABLE);
        slotRepository.save(slot);

        // Save updated record
        recordRepository.save(record);
        parkingProducer.sendExitEvent("Vehicle Exited: " + request.getCarNumber());

        return "Vehicle exited from slot " + slot.getId() + ". Duration: " + duration.toMinutes() + " minutes";
    }

    // ---------------- PARKING HISTORY ----------------
    public List<ParkingRecord> getParkingHistory() {
        // Returns all parking records from DB
        return recordRepository.findAll();
    }
}
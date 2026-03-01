package com.parking.config;

import com.parking.entity.ParkingSlot;
import com.parking.entity.SlotStatus;
import com.parking.repository.ParkingSlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ParkingSlotRepository slotRepository;

    public DataLoader(ParkingSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @Override
    public void run(String... args) {

        if (slotRepository.count() == 0) {
            for (int i = 0; i < 10; i++) {
                slotRepository.save(new ParkingSlot(null, SlotStatus.AVAILABLE));
            }
        }
    }
}
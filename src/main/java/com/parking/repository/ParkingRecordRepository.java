package com.parking.repository;

import com.parking.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingRecordRepository extends JpaRepository<ParkingRecord, Long> {

    Optional<ParkingRecord> findTopByCarNumberAndExitTimeIsNullOrderByEntryTimeDesc(String carNumber);
}
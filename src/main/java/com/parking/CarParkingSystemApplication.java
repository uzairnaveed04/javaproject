package com.parking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class CarParkingSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(CarParkingSystemApplication.class, args);
	}
}
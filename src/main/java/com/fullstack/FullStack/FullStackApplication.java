package com.fullstack.FullStack;
import com.fullstack.FullStack.domain.Car;
import com.fullstack.FullStack.domain.CarRepository;
import com.fullstack.FullStack.domain.OwnerRepository;
import com.fullstack.FullStack.domain.Owner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

//CommandLineRunner lets you run CommandLine codes before the Application has started
@SpringBootApplication
public class FullStackApplication implements CommandLineRunner {

	//include Logback class to create and view logs
	public static final Logger logger = LoggerFactory.getLogger(FullStackApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(FullStackApplication.class, args);
		logger.info("Application started!"); //implementation of Logback class
	}

	private final CarRepository carRepository;
	private final OwnerRepository ownerRepository;

	public FullStackApplication(CarRepository carRepository, OwnerRepository ownerRepository) {
		this.carRepository = carRepository;
		this.ownerRepository = ownerRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		Owner owner1 = new Owner("Arbaj","Ali");
		Owner owner2 = new Owner("Waresa","Shaikh");
		ownerRepository.saveAll(Arrays.asList(owner1,owner2));

		carRepository.save(new Car("Maruti Suzuki", "DZire", "Grey", "********74", 450000, 2022, owner1));
		carRepository.save(new Car("Audi", "M8", "White", "********12", 750000, 2019, owner1));
		carRepository.save(new Car("Opel", "Cyan", "Red", "********60", 1350000, 2025, owner2));

		for (Car car : carRepository.findAll()) {
			logger.info("brand: {}, model: {}", car.getBrand(), car.getModel());
		}
	}
}

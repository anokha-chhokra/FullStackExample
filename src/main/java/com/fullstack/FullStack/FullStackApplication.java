package com.fullstack.FullStack;
import com.fullstack.FullStack.domain.Car;
import com.fullstack.FullStack.domain.CarRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

	public FullStackApplication(CarRepository carRepository) {
		this.carRepository = carRepository;
	}

	@Override
	public void run(String... args) throws Exception {
		carRepository.save(new Car("Maruti Suzuki", "DZire", "Grey", "********74", 450000, 2022));
		carRepository.save(new Car("Audi", "M8", "White", "********12", 750000, 2019));
		carRepository.save(new Car("Opel", "Cyan", "Red", "********60", 1350000, 2025));

		for (Car car : carRepository.findAll()) {
			logger.info("brand: {}, model: {}", car.getBrand(), car.getModel());
		}
	}
}

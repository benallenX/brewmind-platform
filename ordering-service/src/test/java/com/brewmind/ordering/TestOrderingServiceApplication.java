package com.brewmind.ordering;

import org.springframework.boot.SpringApplication;

public class TestOrderingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderingServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

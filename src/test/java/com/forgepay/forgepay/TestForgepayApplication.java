package com.forgepay.forgepay;

import org.springframework.boot.SpringApplication;

public class TestForgepayApplication {

	public static void main(String[] args) {
		SpringApplication.from(ForgepayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

package com.sogel.litewave;

import org.springframework.boot.SpringApplication;

public class TestLitewaveApplication {

	public static void main(String[] args) {
		SpringApplication.from(LitewaveApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

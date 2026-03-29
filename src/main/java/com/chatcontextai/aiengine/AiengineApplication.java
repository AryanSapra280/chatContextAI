package com.chatcontextai.aiengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class AiengineApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiengineApplication.class, args);
	}

}

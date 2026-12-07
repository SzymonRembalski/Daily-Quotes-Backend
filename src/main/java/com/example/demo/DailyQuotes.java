package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DailyQuotes {

	public static void main(String[] args) {
		SpringApplication.run(DailyQuotes.class, args);
	}

	@Bean
	CommandLineRunner getCommandLineRunner(
		DomainRepository domainRepository,
		QuoteRepository quoteRepository
	){
			return new CommandLineRunner() {
				@Override
				public void run(String... args){




				}
			};
	}

}

package com.ljw.factory.config;

import javax.sql.DataSource;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jpa.autoconfigure.EntityManagerFactoryDependsOnPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfig {

	@Bean(initMethod = "migrate")
	Flyway flyway(DataSource dataSource, @Value("${spring.flyway.locations:classpath:db/migration}") String locations) {
		return Flyway.configure()
			.dataSource(dataSource)
			.locations(locations.split(","))
			.load();
	}

	@Configuration
	static class FlywayEntityManagerFactoryDependsOnPostProcessor
		extends EntityManagerFactoryDependsOnPostProcessor {

		FlywayEntityManagerFactoryDependsOnPostProcessor() {
			super("flyway");
		}
	}
}

package org.utej.pharmabackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableMongoRepositories(basePackages = "org.utej.pharmabackend.Repository")
public class PharmaBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PharmaBackendApplication.class, args);
    }

}

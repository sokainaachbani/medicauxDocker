package com.example;


import com.example.entities.patient;
import com.example.repositories.patientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient

public class patientApplication {

    public static void main(String[] args) {
        SpringApplication.run(patientApplication.class, args);
    }


    @Bean
    public CommandLineRunner init(patientRepository patientRepository) {
        return args -> {

            patient u1 = patient.builder()
                    .lastName("achbani")
                    .firstName("sokaina")
                    .email("sokaina729@gmail.com")
                    .build();
            patientRepository.save(u1);

            patient u2 = patient.builder()
                    .lastName("sadik")
                    .firstName("samya")
                    .email("samya729@gmail.com")
                    .build();
            patientRepository.save(u2);

            patient u3 = patient.builder()
                    .lastName("yousefi")
                    .firstName("kawtar")
                    .email("kawtar@gmail.com")
                    .build();
            patientRepository.save(u3);

        };
    }

}
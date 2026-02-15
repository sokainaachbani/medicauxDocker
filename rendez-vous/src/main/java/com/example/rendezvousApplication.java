package com.example;

import com.example.entities.rendezvous;
import com.example.repositories.rendezvousRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication

@EnableDiscoveryClient
@EnableFeignClients
public class rendezvousApplication {
    public static void main(String[] args) {
        SpringApplication.run(rendezvousApplication.class, args);
    }

    @Bean

    public CommandLineRunner commandLineRunner(rendezvousRepository rendezvousRepository) {
        return args -> {
            rendezvous rendezvous1 = rendezvous.builder()
                    .idpatient(Long.valueOf("1"))
                    .idmedecin(Long.valueOf("1"))
                    .daterendezvous(LocalDate.of(2026, 1, 1))
                    .heurerendezvous(LocalTime.of(9, 2, 0))
                    .build();
            rendezvousRepository.save(rendezvous1);

            rendezvous rendezvous2 = rendezvous.builder()
                    .idpatient(Long.valueOf("2"))
                    .idmedecin(Long.valueOf("1"))
                    .daterendezvous(LocalDate.of(2026, 1, 1))
                    .heurerendezvous(LocalTime.of(9, 2, 0))
                    .build();
            rendezvousRepository.save(rendezvous2);

            rendezvous rendezvous3 = rendezvous.builder()
                    .idpatient(Long.valueOf("2"))
                    .idmedecin(Long.valueOf("2"))
                    .daterendezvous(LocalDate.of(2026, 2, 1))
                    .heurerendezvous(LocalTime.of(5, 3, 1))
                    .build();
            rendezvousRepository.save(rendezvous3);
            List<rendezvous> rendezvouss = rendezvousRepository.findAll();

            for (rendezvous rendezvous : rendezvouss) {
                System.out.println(rendezvous.toString());

            }

        };

    }
}
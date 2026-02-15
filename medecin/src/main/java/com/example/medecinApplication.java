package com.example;

import com.example.entities.medecin;
import com.example.repositories.medecinRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient

public class medecinApplication {

    public static void main(String[] args) {
        SpringApplication.run(medecinApplication.class, args);
    }


    @Bean
    public CommandLineRunner init(medecinRepository medecinRepository) {
        return args -> {

            medecin m1= medecin.builder()
                    .lName("achbani")
                    .fName("sokaina")
                    .specialite("rrrrrr")
                    .build();
            medecinRepository.save(m1);

            medecin m2 = medecin.builder()
                    .lName("sadik")
                    .fName("samya")
                    .specialite("mmmmm")
                    .build();
            medecinRepository.save(m2);

            medecin m3 = medecin.builder()
                    .lName("yousefi")
                    .fName("kawtar")
                    .specialite("jjjjjj")
                    .build();
            medecinRepository.save(m3);

        };
    }

}
package com.example.web;

import com.example.modele.medecin;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="medecin")

public interface medecinFeign {

    @GetMapping("/medecins")
    List<medecin> getmedecins();

    @GetMapping("/medecins/{id}")
    medecin getmedecin(@PathVariable Long id);

}

package com.example.web;

import com.example.modele.patient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="patient")

public interface patientFeign {

    @GetMapping("/patients")
    List<patient> getpatients();

    @GetMapping("/patients/{id}")
    patient getpatient(@PathVariable Long id);

}

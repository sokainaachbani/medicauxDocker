package com.example.web;

import com.example.entities.patient;
import com.example.repositories.patientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {
    patientRepository patientRepository;
    public Controller(patientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping("/patients")
    public List<patient> findAll(){
        return patientRepository.findAll();
    }

    @GetMapping("/patients/{id}")
    public patient findById(@PathVariable Long id){
        return patientRepository.findById(id).get();
    }


    @PostMapping("/patients")
    public patient save(@RequestBody patient patient) {
        return patientRepository.save(patient);
    }

    @PutMapping("/patients/{id}")
    public patient update(@PathVariable Long id, @RequestBody patient patient) {
        patient.setIdpatient(id);
        return patientRepository.save(patient);
    }

    @DeleteMapping("/patients/{id}")
    public void delete(@PathVariable Long id) {
        patientRepository.deleteById(id);
    }

}
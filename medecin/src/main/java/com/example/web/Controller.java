package com.example.web;

import com.example.entities.medecin;
import com.example.repositories.medecinRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {
    medecinRepository medecinRepository;
    public Controller(medecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    @GetMapping("/medecins")
    public List<medecin> findAll(){
        return medecinRepository.findAll();
    }

    @GetMapping("/medecins/{id}")
    public medecin findById(@PathVariable Long id){
        return medecinRepository.findById(id).get();
    }


    @PostMapping("/medecins")
    public medecin save(@RequestBody medecin medecin) {
        return medecinRepository.save(medecin);
    }

    @PutMapping("/medecins/{id}")
    public medecin update(@PathVariable Long id, @RequestBody medecin medecin) {
        medecin.setIdmedecin(id);
        return medecinRepository.save(medecin);
    }

    @DeleteMapping("/medecins/{id}")
    public void delete(@PathVariable Long id) {
        medecinRepository.deleteById(id);
    }

}
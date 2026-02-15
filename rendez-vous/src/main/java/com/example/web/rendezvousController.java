package com.example.web;
import com.example.entities.rendezvous;
import com.example.modele.medecin;
import com.example.modele.patient;
import com.example.repositories.rendezvousRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class rendezvousController {
    final private medecinFeign  medecinFeign;
    final  private patientFeign patientFeign;

    public rendezvousController(medecinFeign medecinFeign, patientFeign patientFeign, rendezvousRepository rendezvousRepository) {
        this.medecinFeign = medecinFeign;
        this.patientFeign = patientFeign;
        this.rendezvousRepository = rendezvousRepository;
    }

    final rendezvousRepository rendezvousRepository;




    @GetMapping("/rendezvouss")
    public List<rendezvous> getrendezvouss () {
        List<patient> patients = patientFeign.getpatients();


        List<medecin>  medecins = medecinFeign.getmedecins();
        List<rendezvous> rendezvouss = rendezvousRepository.findAll();

        //List<Emprunt> liste=new ArrayList<>();

        for (rendezvous em : rendezvouss) {

            for (medecin e : medecins)
                if  (e.getIdmedecin()==em.getIdmedecin())
                {em.setMedecin(e);
                    break;}

            for (patient l : patients)
                if (em.getIdpatient()== l.getIdpatient())
                { em.setPatient(l);
                    break;}

        }


        return rendezvouss;

    }

    @GetMapping("/rendezvouss/{id}")
    public rendezvous getrendezvous (@PathVariable("id") Long id) {

        rendezvous rendezvous = rendezvousRepository.findById(id).get();

        patient patient = patientFeign.getpatient(rendezvous.getIdpatient());

        medecin medecin = medecinFeign.getmedecin(rendezvous.getIdmedecin());

        rendezvous.setMedecin(medecin);
        rendezvous.setPatient(patient);

        return rendezvous;
    }

    @PostMapping("/rendezvouss")
    public rendezvous addrendezvous( @RequestBody rendezvous rendezvous) {
        return rendezvousRepository.save(rendezvous);
    }

    @PutMapping("/emprunts/{id}")
    public rendezvous updaterendezvous(@PathVariable Long id, @RequestBody rendezvous rendezvous) {
        rendezvous.setIdrendezvous(id);
        return rendezvousRepository.save(rendezvous);
    }

    @DeleteMapping("/rendezvouss/{id}")
    public void deleterendezvous(@PathVariable Long id) {
        rendezvousRepository.deleteById(id);
    }

}
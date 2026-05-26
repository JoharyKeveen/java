package com.example.vehicule.controller;

import com.example.vehicule.modele.Voiture;
import com.example.vehicule.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoitureController {
    VoitureService voitureService;
    @Autowired
    public VoitureController(VoitureService v)
    {
        this.voitureService=v;
    }

    @GetMapping("/voiture")
    public List<Voiture> getAll()
    {
        return voitureService.getAllVoiture();
    }

    @GetMapping("/voiture/{id}")
    public Voiture getVoiture(@PathVariable("id") int id)
    {
        return voitureService.getVoiture(id);
    }

    @PostMapping("/voiture")
    public void creer(@RequestParam(value = "marque") String marque, @RequestParam(name = "matricule") String matricule,@RequestParam(name = "modele") String modele){
        Voiture v=new Voiture();
        v.setModele(modele);
        v.setMarque(marque);
        v.setMatricule(matricule);
        voitureService.creer(v);
    }

    @PutMapping("/voiture/{id}")
    public void update(@PathVariable("id") int id,@RequestParam(value = "marque") String marque, @RequestParam(name = "matricule") String matricule,@RequestParam(name = "modele") String modele){
        voitureService.update(id, modele, marque, matricule);
    }

    @DeleteMapping("/voiture/{id}")
    public void delete(@PathVariable("id") int id){
        voitureService.delete(id);
    }
}

package com.example.vehicule.controller;

import com.example.vehicule.modele.Kilometrage;
import com.example.vehicule.modele.Voiture;
import com.example.vehicule.service.KilometrageService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class KilometrageController {
    KilometrageService kilometrageService;
    @GetMapping("/kilometrages")
    public List<Kilometrage> getAll()
    {
        return kilometrageService.getAllKilometrage();
    }

    @GetMapping("/kilometrages/{id}")
    public Kilometrage getKilometrage(@PathVariable("id") int id)
    {
        return kilometrageService.getKilometrage(id);
    }

    @PostMapping("/kilometrage")
    public void creer(@RequestParam(value = "id_voiture") int id_voiture, @RequestParam(name = "debutkm") double debutkm, @RequestParam(name = "finkm") double finkm){
        Voiture v=new Voiture();
        v.setId(id_voiture);
        Kilometrage k=new Kilometrage();
        k.setVoiture(v);
        k.setDebutkm(debutkm);
        k.setFinkm(finkm);
        kilometrageService.creer(k);
    }

    @PutMapping("/kilometrage/{id}")
    public void update(@PathVariable("id") int id,@RequestParam(value = "id_voiture") int id_voiture, @RequestParam(name = "debutkm") double debutkm,@RequestParam(name = "finkm") double finkm){
        kilometrageService.update(id, id_voiture, debutkm, finkm);
    }

    @DeleteMapping("/kilometrage/{id}")
    public void delete(@PathVariable("id") int id){
        kilometrageService.delete(id);
    }
}

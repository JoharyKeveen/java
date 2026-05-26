package com.example.vehicule.service;

import com.example.vehicule.modele.Kilometrage;
import com.example.vehicule.modele.Voiture;
import com.example.vehicule.repository.KilometrageDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KilometrageService {
    @Autowired
    KilometrageDAO kilometrageDAO;
    public void creer(Kilometrage v)
    {
        kilometrageDAO.save(v);
    }
    public List<Kilometrage> getAllKilometrage()
    {
        return kilometrageDAO.findAll();
    }
    public Kilometrage getKilometrage(int id){return kilometrageDAO.findById(id).get();}

    public void update(int id,int id_voiture,double debutkm,double finkm){
        Kilometrage k = kilometrageDAO.findById(id).get();
        Voiture v=new Voiture();
        v.setId(id_voiture);
        k.setVoiture(v);
        k.setDebutkm(debutkm);
        k.setFinkm(finkm);
        kilometrageDAO.save(k);
    }
    public void delete(int id)
    {
        kilometrageDAO.deleteById(id);
    }
}

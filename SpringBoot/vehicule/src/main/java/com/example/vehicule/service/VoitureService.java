package com.example.vehicule.service;

import com.example.vehicule.modele.Voiture;
import com.example.vehicule.repository.VoitureDAO;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {
    @Autowired
    VoitureDAO voitureDAO;
    public void creer(Voiture v)
    {
        voitureDAO.save(v);
    }
    public List<Voiture> getAllVoiture()
    {
        return voitureDAO.findAll();
    }
    public Voiture getVoiture(int id){return voitureDAO.findById(id).get();}
    public void update(int id,String modele,String marque,String matricule){
        Voiture v = voitureDAO.findById(id).get();
        v.setMatricule(matricule);
        v.setModele(modele);
        v.setMarque(marque);
        voitureDAO.save(v);
    }
    public void delete(int id)
    {
        voitureDAO.deleteById(id);
    }
}

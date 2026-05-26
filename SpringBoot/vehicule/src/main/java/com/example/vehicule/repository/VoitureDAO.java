package com.example.vehicule.repository;

import com.example.vehicule.modele.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoitureDAO extends JpaRepository<Voiture,Integer> {
}

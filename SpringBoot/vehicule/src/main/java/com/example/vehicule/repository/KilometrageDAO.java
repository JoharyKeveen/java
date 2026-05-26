package com.example.vehicule.repository;

import com.example.vehicule.modele.Kilometrage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KilometrageDAO extends JpaRepository<Kilometrage,Integer> {
}

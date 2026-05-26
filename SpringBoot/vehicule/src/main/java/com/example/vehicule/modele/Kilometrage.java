package com.example.vehicule.modele;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "kilometrages")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Kilometrage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_voiture",referencedColumnName = "id")
    Voiture voiture;
    double debutkm;
    double finkm;
}

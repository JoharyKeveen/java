package com.example.last.model;

public class Symptome {
    int idSymptome;
    String designation;

    public int getIdSymptome() {
        return idSymptome;
    }

    public void setIdSymptome(int idSymptome) {
        this.idSymptome = idSymptome;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Symptome() {
    }

    public Symptome(int idSymptome, String designation) {
        this.idSymptome = idSymptome;
        this.designation = designation;
    }

    public Symptome(String designation) {
        this.designation = designation;
    }
}

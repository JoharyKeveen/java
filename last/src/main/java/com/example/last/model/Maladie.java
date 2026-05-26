package com.example.last.model;

public class Maladie {
    int idMaladie;
    String designation;

    public int getIdMaladie() {
        return idMaladie;
    }

    public void setIdMaladie(int idMaladie) {
        this.idMaladie = idMaladie;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Maladie() {
    }

    public Maladie(int idMaladie, String designation) {
        this.idMaladie = idMaladie;
        this.designation = designation;
    }

    public Maladie(String designation) {
        this.designation = designation;
    }
}

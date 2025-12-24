package com.example.mynotes.model;

import java.io.Serializable;

/**
 * Classe représentant une Note
 * IMPORTANT : Implémente Serializable pour permettre le passage via Intent
 */
public class Note implements Serializable {

    // ✅ serialVersionUID est OBLIGATOIRE pour Serializable
    private static final long serialVersionUID = 1L;

    private String nom;
    private String desc;
    private String date;
    private String priorite;

    // Constructeur
    public Note(String nom, String desc, String date, String priorite) {
        this.nom = nom;
        this.desc = desc;
        this.date = date;
        this.priorite = priorite;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getDesc() {
        return desc;
    }

    public String getDate() {
        return date;
    }

    public String getPriorite() {
        return priorite;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    @Override
    public String toString() {
        return "Note{" +
                "nom='" + nom + '\'' +
                ", desc='" + desc + '\'' +
                ", date='" + date + '\'' +
                ", priorite='" + priorite + '\'' +
                '}';
    }
}
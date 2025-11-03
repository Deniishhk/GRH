package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.time.*;
/**
 *
 * @author itel
 */
public class AgeMod {
    private int id;
    private String nom;
    private String grade;
    private String matricule;
    private String sexe;
    private double montant;
    private String affectation;
    private LocalDate date;
    private String presence;
    public AgeMod(int id, String nom, String grade, String matricule, String sexe, double montant, String affectation, LocalDate date) {
        this.id = id;
        this.nom = nom;
        this.grade = grade;
        this.matricule = matricule;
        this.sexe = sexe;
        this.montant = montant;
        this.affectation = affectation;
        this.date = date;
    }
    public AgeMod(String nom, String grade, String matricule, String sexe, double montant, String affectation, LocalDate date) {
        this.nom = nom;
        this.grade = grade;
        this.matricule = matricule;
        this.sexe = sexe;
        this.montant = montant;
        this.affectation = affectation;
        this.date = date;
    }
    public AgeMod(int id, String nom, String matricule, LocalDate date, String presence) {
        this.id = id;
        this.nom = nom;
        this.matricule = matricule;
        this.date = date;
        this.presence = presence;
    }
    public AgeMod(int id, String nom, LocalDate date, String presence) {
        this.id = id;
        this.nom = nom;
        this.date = date;
        this.presence = presence;
    }
    public AgeMod() {
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public String getAffectation() {
        return affectation;
    }

    public void setAffectation(String affectation) {
        this.affectation = affectation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getPresence() {
        return presence;
    }

    public void setPresence(String presence) {
        this.presence = presence;
    }
    
}

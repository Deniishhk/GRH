/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author itel
 */
public class Agen {
    private int id;
    private String bureau;
    private String nom;
    private String sexe;
    private String ville;
    private LocalDate date_naissance;
    private String province;
    private String etat_civil;
    private String matricule;
    private String fonction;
    private String activite;
    private int enfant;
    private String position_adm;
    private String niveau_etud;
    private String filiere;
    public Agen(int id, String bureau, String nom, String sexe, String ville, LocalDate date_naissance, String province, String etat_civil, String matricule, String fonction, String activite, int enfant, String position_adm, String niveau_etud, String filiere) {
        this.id = id;
        this.bureau = bureau;
        this.nom = nom;
        this.sexe = sexe;
        this.ville = ville;
        this.date_naissance = date_naissance;
        this.province = province;
        this.etat_civil = etat_civil;
        this.matricule = matricule;
        this.fonction = fonction;
        this.activite = activite;
        this.enfant = enfant;
        this.position_adm = position_adm;
        this.niveau_etud = niveau_etud;
        this.filiere = filiere;
    }
    public Agen(int id, String nom, String matricule, String fonction, String activite) {
        this.id = id;
        this.nom = nom;
        this.matricule = matricule;
        this.fonction = fonction;
        this.activite = activite;
    }
    public Agen() {
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBureau() {
        return bureau;
    }

    public void setBureau(String bureau) {
        this.bureau = bureau;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public LocalDate getDate_naissance() {
        return date_naissance;
    }

    public void setDate_naissance(LocalDate date_naissance) {
        this.date_naissance = date_naissance;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getEtat_civil() {
        return etat_civil;
    }

    public void setEtat_civil(String etat_civil) {
        this.etat_civil = etat_civil;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getFonction() {
        return fonction;
    }

    public void setFonction(String fonction) {
        this.fonction = fonction;
    }

    public String getActivite() {
        return activite;
    }

    public void setActivite(String activite) {
        this.activite = activite;
    }

    public int getEnfant() {
        return enfant;
    }

    public void setEnfant(int enfant) {
        this.enfant = enfant;
    }

    public String getPosition_adm() {
        return position_adm;
    }

    public void setPosition_adm(String position_adm) {
        this.position_adm = position_adm;
    }

    public String getNiveau_etud() {
        return niveau_etud;
    }

    public void setNiveau_etud(String niveau_etud) {
        this.niveau_etud = niveau_etud;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }      
    
}

package edu.cegepvicto.demoliste;

import java.time.LocalDate;

/**
 * Représente une personne employée dont on peut sélectionner le profil complet
 */
public class Employe {

    /**
     * Prénom de la personne employée
     */
    private String prenom;

    /**
     * Nom de la personne employée
     */
    private String nom;

    /**
     * Fonction au sein de l'entreprise de la personne
     */
    private String fonction;

    /**
     * Date de naissance de la personne
     */
    private LocalDate dateNaissance;

    /**
     * Salaire de la personne
     */
    private float salaire;

    public Employe(String prenom, String nom, String fonction, String cheminPhoto, LocalDate dateNaissance,
                   float salaire) {
        this.prenom = prenom;
        this.nom = nom;
        this.fonction = fonction;
        this.dateNaissance = dateNaissance;
        this.salaire = salaire;
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + fonction + ")";
    }

    public String getPrenom() {
        return prenom;
    }

    public String getFonction() {
        return fonction;
    }

    public String getNom() {
        return nom;
    }

    public LocalDate getDateNaissance(){
        return dateNaissance;
    }

    public float getSalaire(){
        return salaire;
    }
}

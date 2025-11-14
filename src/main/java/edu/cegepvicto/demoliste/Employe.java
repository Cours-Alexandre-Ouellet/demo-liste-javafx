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
     * Salaire annuel de la personne
     */
    private float salaire;

    /**
     * Crée un nouvel employé à partir de l'ensemble de ses données
     * @param prenom le prénom de l'employé
     * @param nom le nom de l'employé
     * @param fonction la fonction occupée dans l'entreprise
     * @param dateNaissance la date de naissance
     * @param salaire le salaire annuel
     */
    public Employe(String prenom, String nom, String fonction, LocalDate dateNaissance,
                   float salaire) {
        this.prenom = prenom;
        this.nom = nom;
        this.fonction = fonction;
        this.dateNaissance = dateNaissance;
        this.salaire = salaire;
    }

    /**
     * Accesseur du prénom de l'employé.
     * @return le prénom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Accesseur de la fonction de l'employé.
     * @return la fonction de travail.
     */
    public String getFonction() {
        return fonction;
    }

    /**
     * Accesseur du nom de l'employé.
     * @return le nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Accesseur de la date de naissance.
     * @return la date de naissance
     */
    public LocalDate getDateNaissance(){
        return dateNaissance;
    }

    /**
     * Accesseur du salaire annuel de l'employé.
     * @return le salaire
     */
    public float getSalaire(){
        return salaire;
    }

    /**
     * Affichage des données de la personne
     * @return une chaîne identifiant la personne
     */
    @Override
    public String toString() {
        return prenom + " " + nom + " (" + fonction + ")";
    }
}

package edu.cegepvicto.demoliste.elementliste;

import edu.cegepvicto.demoliste.Employe;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Gère l'affichage d'un élément dans la liste des employés
 */
public class ElementListeEmployeController {

    /**
     * Référence sur l'employé affiché
     */
    private Employe employe;

    /**
     * Affiche le nom de la personne employée
     */
    @FXML
    private Label listeEmployeNom;

    /**
     * Affiche la fonction de travail de l'employé
     */
    @FXML
    private Label listeEmployeFonction;

    /**
     * Affecte l'employé qui est affiché dans la liste
     * @param employe l'employé affiché
     */
    public void setEmploye(Employe employe)
    {
        this.employe = employe;
        listeEmployeNom.setText(employe.getPrenom() + " " + employe.getNom());
        listeEmployeFonction.setText(employe.getFonction());
    }

}

package edu.cegepvicto.demoliste.elementliste;

import edu.cegepvicto.demoliste.Employe;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ElementListeEmployeController {

    /**
     * Référence sur l'employé affiché
     */
    private Employe employe;

    @FXML
    private Label listeEmployeNom;

    @FXML
    private Label listeEmployeFonction;

    public void setEmploye(Employe employe)
    {
        this.employe = employe;
        listeEmployeNom.setText(employe.getPrenom() + " " + employe.getNom());
        listeEmployeFonction.setText(employe.getFonction());
    }

}

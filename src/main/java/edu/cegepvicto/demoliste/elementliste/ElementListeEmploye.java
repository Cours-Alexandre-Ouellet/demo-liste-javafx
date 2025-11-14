package edu.cegepvicto.demoliste.elementliste;

import edu.cegepvicto.demoliste.Employe;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ListCell;

/**
 * Classe pour afficher un élément dans la liste view
 */
public class ElementListeEmploye extends ListCell<Employe> {

    /**
     * Référence au contrôleur qui gère l'interface de l'item de la liste
     */
    private ElementListeEmployeController controleur;

    /**
     * Le noeud à la base de l'item de la liste
     */
    private Node racine;

    /**
     * Construit une nouvelle ligne pour afficher un employé dans la liste
     */
    public ElementListeEmploye() {
        super();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("elementlisteemploye.fxml"));
            racine = loader.load();
            controleur = loader.getController();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Met à jour la façon d'afficher une ligne de la liste
     * @param employe l'employé à afficher dans l'item
     * @param empty est-ce que l'item est vide
     */
    public void updateItem(Employe employe, boolean empty) {
        super.updateItem(employe, empty);
        if (empty || employe == null) {
            setGraphic(null);
        } else {
            controleur.setEmploye(employe);
            setGraphic(racine);
        }
    }
}

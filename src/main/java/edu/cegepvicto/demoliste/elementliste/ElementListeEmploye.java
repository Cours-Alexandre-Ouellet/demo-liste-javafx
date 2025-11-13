package edu.cegepvicto.demoliste.elementliste;

import edu.cegepvicto.demoliste.Employe;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ListCell;

/**
 * Classe pour afficher un élément dans la liste view
 */
public class ElementListeEmploye extends ListCell<Employe> {

    private ElementListeEmployeController controleur;

    private Node racine;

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

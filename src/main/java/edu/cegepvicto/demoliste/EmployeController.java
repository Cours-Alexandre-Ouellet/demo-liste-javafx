package edu.cegepvicto.demoliste;

import edu.cegepvicto.demoliste.elementliste.ElementListeEmploye;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class EmployeController {
    @FXML
    private ListView<Employe> listeAfficherEmployes;

    private ObservableList<Employe> employes;

    @FXML
    private TextField nom;

    @FXML
    private TextField prenom;

    @FXML
    private TextField fonction;

    @FXML
    private TextField ddn;

    @FXML
    private TextField salaire;

    @FXML
    private void initialize(){
        List<Employe> fixturesEmployes = new ArrayList<>();
        fixturesEmployes.add(new Employe("Bob", "Bobbidou", "Directeur", "../bob.png",
                LocalDate.of(1980, 5,16), 124471));
        fixturesEmployes.add(new Employe("Clara", "Lamontagne", "Gestionnaire de projet",
                "../clara.png", LocalDate.of(1974, 11, 22), 107412));

        employes = FXCollections.observableList(fixturesEmployes);
        listeAfficherEmployes.setCellFactory(param -> new ElementListeEmploye());
        listeAfficherEmployes.setItems(employes);

        // On sélectionne un employé à la fois
        listeAfficherEmployes.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        listeAfficherEmployes.getSelectionModel().getSelectedItems().addListener(
                new ListChangeListener<Employe>() {
                    @Override
                    public void onChanged(Change<? extends Employe> change) {
                        while(change.next()) {
                        if(change.wasAdded()) {
                            afficherInfoEmploye(change.getAddedSubList().getFirst());
                        }
                        else if(change.wasRemoved()) {
                            afficherInfoEmploye(null);
                        }
                        }
                    }
                }
        );

        // Sélection par défaut de la première personne
        listeAfficherEmployes.getSelectionModel().selectFirst();
        afficherInfoEmploye(employes.getFirst());
    }

    private void afficherInfoEmploye(Employe employe)
    {
        if(employe == null) {
            effacerDonneesInfo();
            return;
        }

        nom.setText(employe.getNom());
        prenom.setText(employe.getPrenom());
        fonction.setText(employe.getFonction());
        ddn.setText(employe.getDateNaissance().format(DateTimeFormatter.ISO_LOCAL_DATE));
        salaire.setText(String.format("%.2f", employe.getSalaire()));
    }

    private void effacerDonneesInfo(){
        nom.setText("");
        prenom.setText("");
        fonction.setText("");
        ddn.setText("");
        salaire.setText("");
    }
}
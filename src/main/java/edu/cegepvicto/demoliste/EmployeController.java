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

/**
 * Affiche la vue pour gérer les employés
 */
public class EmployeController {
    /**
     * Liste tous les employés et permet leur sélection
     */
    @FXML
    private ListView<Employe> listeAfficherEmployes;

    /**
     * Liste observable d'employés
     */
    private ObservableList<Employe> employes;

    /**
     * Le champ pour renseigner le nom d'un employé
     */
    @FXML
    private TextField nom;

    /**
     * Le champ pour renseigner le prénom d'un employé.
     */
    @FXML
    private TextField prenom;

    /**
     * Le champ pour renseigner la fonction de travail d'un employé
     */
    @FXML
    private TextField fonction;

    /**
     * Le champ pour renseigner la date de naissance d'un employé
     */
    @FXML
    private TextField ddn;

    /**
     * Le champ pour renseigner la salaire annuel de naissance d'un employé
     */
    @FXML
    private TextField salaire;

    /**
     * Employé sélectionné dans la liste
     */
    private Employe employeSelectionne;

    /**
     * Initialise le contenu de la fenêtre
     */
    @FXML
    private void initialize() {
        // Création des employés
        List<Employe> fixturesEmployes = new ArrayList<>();
        fixturesEmployes.add(new Employe("Bob", "Bobbidou", "Directeur",
                LocalDate.of(1980, 5, 16), 124471));
        fixturesEmployes.add(new Employe("Clara", "Lamontagne", "Gestionnaire de projet",
                LocalDate.of(1974, 11, 22), 107412));

        // Peuplement des listes
        employes = FXCollections.observableList(fixturesEmployes);

        // Affectation de la factory pour créer les lignes
        listeAfficherEmployes.setCellFactory(param -> new ElementListeEmploye());
        listeAfficherEmployes.setItems(employes);

        // On sélectionne un employé à la fois
        listeAfficherEmployes.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Réaction à la sélection
        listeAfficherEmployes.getSelectionModel().getSelectedItems().addListener(
                new ListChangeListener<Employe>() {
                    @Override
                    public void onChanged(Change<? extends Employe> change) {
                        while (change.next()) {
                            if (change.wasAdded()) {
                                selectionnerEmploye(change.getAddedSubList().getFirst());
                            } else if (change.wasRemoved()) {
                                selectionnerEmploye(null);
                            }
                        }
                    }
                }
        );

        // Sélection par défaut de la première personne
        listeAfficherEmployes.getSelectionModel().selectFirst();
    }

    /**
     * Affiche les informations détaillées d'un employé
     *
     * @param employe l'employé à afficher. Si null, alors on réinitialise les champs
     */
    private void afficherInfoEmploye(Employe employe) {
        if (employe == null) {
            effacerDonneesInfo();
            return;
        }

        nom.setText(employe.getNom());
        prenom.setText(employe.getPrenom());
        fonction.setText(employe.getFonction());
        ddn.setText(employe.getDateNaissance().format(DateTimeFormatter.ISO_LOCAL_DATE));
        salaire.setText(String.format("%.2f", employe.getSalaire()));
    }

    /**
     * Efface toutes les données des employés
     */
    private void effacerDonneesInfo() {
        nom.setText("");
        prenom.setText("");
        fonction.setText("");
        ddn.setText("");
        salaire.setText("");
    }

    /**
     * Sélectionne un nouvel employé à afficher
     * @param employe l'employé sélectionné
     */
    private void selectionnerEmploye(Employe employe){

        if(employeSelectionne == employe) {
            return;
        }

        effacerDonneesInfo();
        employeSelectionne = employe;
        afficherInfoEmploye(employeSelectionne);
    }

    /**
     * Ajoute un nouvel employé
     */
    @FXML
    private void ajouterEmploye() {
        Employe nouvelEmploye = new Employe("", "", "À indiquer", LocalDate.now(), 0.0f);
        employes.add(nouvelEmploye);

        listeAfficherEmployes.getSelectionModel().selectLast();
    }

    /**
     * Supprime l'employé sélectionné
     */
    @FXML
    private void supprimerEmploye() {
        if (employeSelectionne != null) {
            employes.remove(employeSelectionne);
            listeAfficherEmployes.getSelectionModel().selectFirst();
        }
    }
}
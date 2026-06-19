package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.scene.control.*;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.ContenuPiece;
import fr.univorleans.iut45.briquiuto.metier.Figurine;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;

public class ControleurBoutonModifierCatalogue implements EventHandler<ActionEvent> {

    private PageAdmin vue;
    private Catalogue modele;

    public ControleurBoutonModifierCatalogue(PageAdmin vue, Catalogue modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Boite selectionnee = this.vue.getBoiteSelectionneCatalogue();
        if (selectionnee != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText("Modifier la boîte : " + selectionnee.getNomBoite() + " ?");
            confirmation.setContentText("Pour modifier la boite.");
                
            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                this.vue.setBoiteSelectionnee(selectionnee);
                this.vue.modeModifier(selectionnee);
                ObservableList<ContenuPiece> listeDonnees = FXCollections.observableArrayList();
                List<ContenuPiece> lesPieces = new ArrayList<>();
                lesPieces.addAll(this.modele.getGestionnaireBoites().getLesContenusPieces());
                listeDonnees.addAll(lesPieces);
                this.vue.setTablePiece(listeDonnees);
                ObservableList<Figurine> listeDonneesFigurine = FXCollections.observableArrayList();
                List<Figurine> lesFigurines = new ArrayList<>();
                lesFigurines.addAll(this.modele.getGestionnaireBoites().getLesFigurines());
                listeDonneesFigurine.addAll(lesFigurines);
                this.vue.setTableFigurine(listeDonneesFigurine);
                ObservableList<Boite> listeDonneesBoite = FXCollections.observableArrayList();
                List<Boite> lesBoites = new ArrayList<>();
                lesBoites.addAll(this.modele.getGestionnaireBoites().getAllBoites());
                listeDonneesBoite.addAll(lesBoites);
                listeDonneesBoite.remove(selectionnee);
                this.vue.setTableBoite(listeDonneesBoite);

            }
        } else {
            this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner une boîte à supprimer.");
        }
    }
}

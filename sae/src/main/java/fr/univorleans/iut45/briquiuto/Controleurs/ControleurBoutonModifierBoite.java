package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.ContenuPiece;
import fr.univorleans.iut45.briquiuto.metier.Figurine;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;

public class ControleurBoutonModifierBoite implements EventHandler<ActionEvent> {

    private PageAdmin vue;
    private Catalogue modele;

    public ControleurBoutonModifierBoite(PageAdmin vue, Catalogue modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button bouton = (Button) actionEvent.getSource();
        String valeur = bouton.getText();
        switch (valeur) {
            case "Ajouter Pièce":
                ContenuPiece selectionnee = this.vue.getContenuPiecesSelectionne();
                if (selectionnee != null) {
                    Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                    confirmation.setTitle("Confirmation");
                    confirmation.setHeaderText("Ajouter la pièce : " + selectionnee.getNom() + " ?");
                    confirmation.setContentText("Pour ajouter la pièce.");
                        
                    Optional<ButtonType> result = confirmation.showAndWait();
                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        try {
                            this.modele.ajoutPiece(this.vue.getBoiteSelectioneeModifier().getNumBoite(), selectionnee.getNum(), selectionnee.getCouleur().getIdCoul());
                        } catch (Exception e) {
                            Alert alert = new Alert(AlertType.ERROR);
                            alert.setTitle("Tentative d'ajout de pièce échoué");
                            alert.setHeaderText(null);
                            alert.setContentText("La pièce n'a pas pu être ajoutée");
                            alert.showAndWait();
                        }

                    }
                } else {
                    this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner une pièce à ajouter");
                }
                break;

            case "Ajouter Figurine":
                Figurine selectionneeFigurine = this.vue.getFigurineSelectionne();
                if (selectionneeFigurine != null) {
                    Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                    confirmation.setTitle("Confirmation");
                    confirmation.setHeaderText("Ajouter la figurine : " + selectionneeFigurine.getNomFig() + " ?");
                    confirmation.setContentText("Pour ajouter la figurine.");
                        
                    Optional<ButtonType> result = confirmation.showAndWait();
                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        try {
                            this.modele.ajoutFigurine(this.vue.getBoiteSelectioneeModifier().getNumBoite(), selectionneeFigurine.getIdFig());
                        } catch (Exception e) {
                            Alert alert = new Alert(AlertType.ERROR);
                            alert.setTitle("Tentative d'ajout de figurine échoué");
                            alert.setHeaderText(null);
                            alert.setContentText("La figurine n'a pas pu être ajoutée");
                            alert.showAndWait();
                        }

                    }
                } else {
                    this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner une figurine à ajouter");
                }
                break;

            case "Ajouter Boite":
                Boite selectionneeBoite = this.vue.getBoiteSelectionne();
                if (selectionneeBoite != null) {
                    Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                    confirmation.setTitle("Confirmation");
                    confirmation.setHeaderText("Ajouter la boite : " + selectionneeBoite.getNomBoite() + " ?");
                    confirmation.setContentText("Pour ajouter la boite.");
                        
                    Optional<ButtonType> result = confirmation.showAndWait();
                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        try {
                            this.modele.ajoutSousBoite(this.vue.getBoiteSelectioneeModifier().getNumBoite(), selectionneeBoite.getNumBoite());
                        } catch (Exception e) {
                            Alert alert = new Alert(AlertType.ERROR);
                            alert.setTitle("Tentative d'ajout de boite échoué");
                            alert.setHeaderText(null);
                            alert.setContentText("La boite n'a pas pu être ajoutée");
                            alert.showAndWait();
                        }

                    }
                } else {
                    this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner une boite à ajouter");
                }
                break;

            default:
                break;
        }
        
    }
}

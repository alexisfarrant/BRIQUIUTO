package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.metier.Boite;

import java.sql.SQLException;
import java.util.Optional;

import org.slf4j.helpers.Util;

import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;
import fr.univorleans.iut45.briquiuto.exception.ExceptionUtilisateurPasSupprimable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;


public class ControleurBoutonSupprimerUtilisateur implements EventHandler<ActionEvent> {

    private BriquIutO app;
    private PageAdmin vue;

    public ControleurBoutonSupprimerUtilisateur(PageAdmin vue, BriquIutO app){
        this.vue = vue;
        this.app = app;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Utilisateur selectionnee = this.vue.getBoiteSelectionneUtilisateur();
        if (selectionnee != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText("Supprimer l'utilisateur' : " + selectionnee.getIdentifiant() + " ?");
            confirmation.setContentText("Cette action supprimera définitivement l'utilisateur'.");
                
            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    this.app.getMaConnexion().supprimerUtilisateur(selectionnee);
                    ObservableList<Utilisateur> listeDonnees = FXCollections.observableArrayList();
                    listeDonnees.addAll(this.app.getMaConnexion().getAllUtilisateurs());
                    this.vue.setTableUtilisateur(listeDonnees);
                } catch (SQLException e) {
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Erreur"); 
                    alert.setHeaderText(null); 
                    alert.setContentText("L'utilisateur n'a pas pu être supprimée"); 
                    alert.showAndWait();
                } catch(ExceptionUtilisateurPasSupprimable e){
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Erreur"); 
                    alert.setHeaderText(null); 
                    alert.setContentText("L'administrateur de l'application ne peut pas être supprimée"); 
                    alert.showAndWait();
                }
            }
        } else {
            this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner un utilisateur à supprimer.");
        }
    }
}

package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.Optional;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;


public class ControleurBoutonSupprimerCollection implements EventHandler<ActionEvent> {

    private BriquIutO vue;
    private Collection modele;

    public ControleurBoutonSupprimerCollection(BriquIutO vue, Collection modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Boite selectionnee = this.vue.getBoiteSelectionneCollection().getBoite();
        if (selectionnee != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText("Supprimer la boîte : " + selectionnee.getNomBoite() + " ?");
            confirmation.setContentText("Cette action supprimera la boite de votre collection.");
                
            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try{
                    this.modele.supprimerBoite(selectionnee);
                    ObservableList<TableauCollection> listeDonnees = FXCollections.observableArrayList();
                    listeDonnees.addAll(this.modele.getTableauCollection());
                    this.vue.setTableCollection(listeDonnees);
                }
                catch(Exception e){
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Erreur"); 
                    alert.setHeaderText(null); 
                    alert.setContentText("La boite n'a pas pu être supprimée"); 
                    alert.showAndWait();
                }
            }
        } else {
            
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Sélection requise"); 
        alert.setHeaderText(null); 
        alert.setContentText("Veuillez sélectionner une boîte à ajouter."); 
        alert.showAndWait();
        }
    }
}

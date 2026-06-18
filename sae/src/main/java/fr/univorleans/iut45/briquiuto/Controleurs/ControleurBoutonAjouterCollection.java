package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.Optional;
import javafx.scene.control.*;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;

public class ControleurBoutonAjouterCollection implements EventHandler<ActionEvent> {

    private BriquIutO vue;
    private Collection modele;

    public ControleurBoutonAjouterCollection(BriquIutO vue, Collection modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Boite selectionnee = this.vue.getBoiteSelectionneResultats();
        if (selectionnee != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText("Ajouter la boîte : " + selectionnee.getNomBoite() + " ?");
            confirmation.setContentText("Cette action ajoutera la boite a votre collection.");
                
            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                if (this.modele.getMaCollection().get(selectionnee) == null){
                    try{
                        this.modele.ajouterCollection(selectionnee, 1);
                    }
                    catch(Exception e){
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Erreur"); 
                        alert.setHeaderText(null); 
                        alert.setContentText("La boite n'a pas pu être ajoutée"); 
                        alert.showAndWait();
                    }
                    
                }
                else{
                    try{
                        this.modele.ajouterCollection(selectionnee, this.modele.getMaCollection().get(selectionnee) + 1);
                    }
                    catch(Exception e){
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Erreur"); 
                        alert.setHeaderText(null); 
                        alert.setContentText("La boite n'a pas pu être ajoutée"); 
                        alert.showAndWait();
                    }
                    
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

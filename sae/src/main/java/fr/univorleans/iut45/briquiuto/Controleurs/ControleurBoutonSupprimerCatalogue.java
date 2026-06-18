package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import java.util.Optional;
import javafx.scene.control.*;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;

public class ControleurBoutonSupprimerCatalogue implements EventHandler<ActionEvent> {

    private PageAdmin vue;
    private Catalogue modele;

    public ControleurBoutonSupprimerCatalogue(PageAdmin vue, Catalogue modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Boite selectionnee = this.vue.getBoiteSelectionneCatalogue();
        if (selectionnee != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation");
            confirmation.setHeaderText("Supprimer la boîte : " + selectionnee.getNomBoite() + " ?");
            confirmation.setContentText("Cette action supprimera définitivement la boîte du catalogue.");
                
            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                this.modele.getGestionnaireBoites().getAllBoites().remove(selectionnee);
                this.vue.getListComplete().remove(selectionnee);
                this.vue.majTableau();
            }
        } else {
            this.vue.afficherAlerte("Sélection requise", "Veuillez sélectionner une boîte à supprimer.");
        }
    }
}

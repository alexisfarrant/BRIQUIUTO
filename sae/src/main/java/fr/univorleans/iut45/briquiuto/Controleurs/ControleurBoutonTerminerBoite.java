package fr.univorleans.iut45.briquiuto.Controleurs;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.Couleur;
import fr.univorleans.iut45.briquiuto.metier.Piece;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ControleurBoutonTerminerBoite implements EventHandler<ActionEvent> {

        private TextArea textAreaAffichage;
        private Catalogue catalogue;

        private TextField tfNomBoite;

        public ControleurBoutonTerminerBoite(Catalogue cat, TextArea liste , TextField nboite){
            this.catalogue = cat;
            this.textAreaAffichage = liste;
            this.tfNomBoite = nboite;
        }

        @Override
        public void handle(ActionEvent event) {
                String nomBoite = tfNomBoite.getText();
                if (nomBoite.isEmpty()) {
                        Alert alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Erreur");
                        alert.setHeaderText("Nom de boîte manquant");
                        alert.setContentText("Veuillez entrer un nom pour la boîte.");
                        alert.showAndWait();
                        return;
                }

                if (catalogue.getGestionnaireBoites().estDejaUtilise(nomBoite)) {
                        Alert alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Erreur");
                        alert.setHeaderText("Nom de boîte déjà utilisé");
                        alert.setContentText("Veuillez choisir un nom unique pour la boîte.");
                        alert.showAndWait();
                        return;
                }

                


        
        }
    
}

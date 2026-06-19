package fr.univorleans.iut45.briquiuto.Controleurs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

                Map<String, List<Integer>> lesPieces = new HashMap<>(); 

                nomBoite = tfNomBoite.getText();

                
                String texteComplet =  textAreaAffichage.getText();

  
                String[] lignes = texteComplet.split("\n");

                for (String ligne : lignes) {
                        if (!ligne.trim().isEmpty()) {                        
                                String[] arguments = ligne.split("\\|");

                                int numpiece = Integer.parseInt(arguments[1]);

                                
                        }
                }


                catalogue.composerBoitePersonnalise(nomBoite, null);;


        
        }
    
}

package fr.univorleans.iut45.briquiuto.Controleurs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.ContenuPiece;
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

    public ControleurBoutonTerminerBoite(Catalogue cat, TextArea liste, TextField nboite) {
        this.catalogue = cat;
        this.textAreaAffichage = liste;
        this.tfNomBoite = nboite;
    }

    @Override
    public void handle(ActionEvent event) {
        String nomBoite = tfNomBoite.getText().trim();
        if (nomBoite.isEmpty()) {
            afficherAlerte("Nom de boîte manquant", "Veuillez entrer un nom pour la boîte.");
            return;
        }

        if (catalogue.getGestionnaireBoites().estDejaUtilise(nomBoite)) {
            afficherAlerte("Nom de boîte déjà utilisé", "Veuillez choisir un nom unique pour la boîte.");
            return;
        }

        Map<String, List<Integer>> lesPieces = new HashMap<>(); 
        String texteComplet = textAreaAffichage.getText();
        String[] lignes = texteComplet.split("\n");

        for (String ligne : lignes) {
            if (!ligne.trim().isEmpty()) {                        
                String[] arguments = ligne.split("\\|");

                if (arguments.length >= 4) {
                    String numpiece = arguments[1].trim();
                    String nomCouleur = arguments[2].trim();
                    
                    int idcouleur = catalogue.getNumCouleurByNom(nomCouleur.toLowerCase());
                    int quantite = Integer.parseInt(arguments[3].trim());

                    List<Integer> infosPiece = new ArrayList<>();
                    infosPiece.add(idcouleur);
                    infosPiece.add(quantite);
                    
                    lesPieces.put(numpiece, infosPiece);
                }
            }
        }
        System.out.println("Contenu de la boîte à créer : " + lesPieces);
        try {
            Set<ContenuPiece> contenusPieces = this.catalogue.getLesContenusPieces(lesPieces);
            catalogue.composerBoitePersonnalise(nomBoite, contenusPieces);
            
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText("Boîte créée avec succès");
            alert.setContentText("La boîte '" + nomBoite + "' a été créée avec succès.");
            alert.showAndWait();
            
            ControleurBoutonAjouterPiece.getPanierQuantites().clear();
            ControleurBoutonAjouterPiece.getPanierDescriptions().clear();
            textAreaAffichage.clear();
            tfNomBoite.clear();
            
        } catch (Exception e) {
            afficherAlerte("Erreur lors de la création de la boîte", e.getMessage());
        }
    }
    
    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(titre);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

import javafx.scene.text.Text;


public class ControleurImporter implements EventHandler<ActionEvent> {

    private BriquIutO vue;
    private Catalogue modele;

    public ControleurImporter(Catalogue modele, BriquIutO vue){
        this.modele = modele;
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String parametre = this.vue.getPromptTextParametre();
        String text = this.vue.getTextParametre();
        Boolean bienImportee = false;
        switch (parametre) {
            case "Choisir un nom de thème":
                try {
                    this.modele.chargerBoiteParTheme(text);
                    bienImportee = true;
                } catch (Exception e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative d'importation échoué");
                    alert.setHeaderText("Importation échoué");
                    alert.setContentText("Le thème est mauvais ou n'existe pas");
                    alert.showAndWait();
                }
                break;
            case "Choisir un nom de pièce":
                try {
                    this.modele.chargerBoiteParPiece(text);
                    bienImportee = true;
                } catch (Exception e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative d'importation échoué");
                    alert.setHeaderText("Importation échoué");
                    alert.setContentText("Le nom de la pièce est mauvais ou la pièce n'existe pas");
                    alert.showAndWait();
                }
                break;
            case "Choisir un numéro de boite":
                try {
                    this.modele.chargerBoite(text);
                    Alert alert = new Alert(AlertType.INFORMATION);
                    bienImportee = true;
                } catch (Exception e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative d'importation échoué");
                    alert.setHeaderText("Importation échoué");
                    alert.setContentText("Le numéro de la boite est mauvais ou la boite n'existe pas");
                    alert.showAndWait();
                }
                break;
            case "Choisir un nom de pièce ":
                try {
                    String nomCoul = this.vue.getTextParametre2();
                    this.modele.chargerBoiteParPiece(text, nomCoul);
                    bienImportee = true;
                } catch (Exception e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative d'importation échoué");
                    alert.setHeaderText("Importation échoué");
                    alert.setContentText("Le nom de la pièce ou de la couleur est mauvais ou n'existe pas");
                    alert.showAndWait();
                }
                break;
            default:
                break;
        }
        if (bienImportee){
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Notification d'importation");
            alert.setHeaderText("Les boites ont bien étés importés");
            alert.setContentText(this.modele.getGestionnaireBoites().getAllBoites().size()+ " sont chargés");
            alert.showAndWait();
        }
        this.vue.modeAccueil();
        
    }
}
package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

import javafx.scene.text.Text;


public class ControleurBoutonImporter implements EventHandler<ActionEvent> {

    private BriquIutO vue;

    public ControleurBoutonImporter(BriquIutO vue){
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button boutonClique = (Button) actionEvent.getSource();
        StackPane conteneur = (StackPane) boutonClique.getGraphic();
        Text texteNode = (Text) conteneur.getChildren().get(1);
        String parametre = texteNode.getText();
        switch (parametre) {
            case "Par thème":
                this.vue.modeImporterParTheme();
                break;
            case "Par brique":
                this.vue.modeImporterParBrique();
                break;
            case "Par num":
                this.vue.modeImporterParNum();
                break;
            case "Par pièce":
                this.vue.modeImporterParPiece();
                break;
            default:
                break;
        }
        
    }
}

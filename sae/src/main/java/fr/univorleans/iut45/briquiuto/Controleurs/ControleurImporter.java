package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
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
        String text = this.vue.getTextParemetre();
        switch (parametre) {
            case "thème":
                try {
                    this.modele.chargerBoiteParTheme(text);
                } catch (Exception e) {
                    System.out.println("probleme pour charger les boites");
                }
                break;
            case "brique":
                this.vue.modeImporterParBrique();
                break;
            case "num":
                this.vue.modeImporterParNum();
                break;
            case "pièce":
                this.vue.modeImporterParPiece();
                break;
            default:
                break;
        }
        this.vue.modeAccueil();
        
    }
}
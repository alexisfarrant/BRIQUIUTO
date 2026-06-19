package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;

public class ControleurModeUtilisateur implements EventHandler<ActionEvent> {

    private BriquIutO vue;

    public ControleurModeUtilisateur( BriquIutO vue){
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.vue.modeAccueil();;
    }
}

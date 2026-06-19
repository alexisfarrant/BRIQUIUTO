package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.metier.Boite;

public class ControleurBoutonPageRecherche implements EventHandler<ActionEvent> {

    private BriquIutO vue;

    public ControleurBoutonPageRecherche(BriquIutO vue){
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.vue.modeRecherche();
    }
}

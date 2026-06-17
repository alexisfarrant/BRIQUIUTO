package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;


public class ControleurBoutonCollection implements EventHandler<ActionEvent> {

    private BriquIutO vue;

    public ControleurBoutonCollection(BriquIutO vue){
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        //this.vue.modeCollection();
    }
}

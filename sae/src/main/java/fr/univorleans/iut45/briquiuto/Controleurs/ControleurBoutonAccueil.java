package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;


public class ControleurBoutonAccueil implements EventHandler<ActionEvent> {

    private BriquIutO vue;
    private ConnexionAppli modele;

    public ControleurBoutonAccueil(BriquIutO vue,ConnexionAppli modele){
        this.vue = vue;
        this.modele=modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (modele.getIdentifiant()==null){
            this.vue.desactiverLogo();
        }
        this.vue.modeAccueil();
        
    }
}

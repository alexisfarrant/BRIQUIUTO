package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;

public class ControleurConnexion implements EventHandler<ActionEvent> {

    private ConnexionAppli modele;
    private BriquIutO vue;

    public ControleurConnexion(ConnexionAppli modele, BriquIutO vue){
        this.modele = modele;
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button bouton = (Button) actionEvent.getSource();
        if (bouton.getText().equals("Se connecter")){
            if (this.modele.seConnecter(this.vue.getIdentifiant(), this.vue.getMotDePasse())){
                this.vue.modeAccueil();
            }
        }
    }
}

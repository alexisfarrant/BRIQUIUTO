package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;

import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;

public class ControleurInscription implements EventHandler<ActionEvent> {

    private ConnexionAppli modele;
    private BriquIutO vue;

    public ControleurInscription(ConnexionAppli modele, BriquIutO vue){
        this.modele = modele;
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button bouton = (Button) actionEvent.getSource();
        if (bouton.getText().equals("S'inscrire")){
            if (this.modele.sinscrire(this.vue.getIdentifiant(), this.vue.getMotDePasse())){
                this.vue.modeAccueil();
            }
            else{
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("tentative d'inscription échoué");
                alert.setHeaderText("Inscription échoué");
                alert.setContentText("Cet identifiant est déjà utilisé");
                alert.showAndWait();
                this.vue.modeConnexion();
            }
        }
    }
}

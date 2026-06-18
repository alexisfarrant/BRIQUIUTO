package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;

public class ControleurDeconnexion implements EventHandler<ActionEvent> {

    private ConnexionAppli modele;
    private BriquIutO vue;
    private Collection collection;

    public ControleurDeconnexion(ConnexionAppli modele, BriquIutO vue, Collection collection){
        this.modele = modele;
        this.vue = vue;
        this.collection = collection;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        if (this.modele.getIdentifiant()!= null){
            this.vue.modeConnexion();
            this.collection.setIdentifiant(null);
            this.modele.setIdentifiant(null);
            this.modele.setRole(null);

        }
        else{
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("tentative de déconnection échoué");
            alert.setHeaderText("Déconnection échoué");
            alert.setContentText("Vous n'êtes pas connecté");
            alert.showAndWait();
            this.vue.modeConnexion();
            
        }
    }
}

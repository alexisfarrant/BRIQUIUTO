package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin; // À ajouter si nécessaire

public class ControleurConnexion implements EventHandler<ActionEvent> {

    private ConnexionAppli modele;
    private BriquIutO vue;
    private Collection collection;

    public ControleurConnexion(ConnexionAppli modele, BriquIutO vue, Collection collection){
        this.modele = modele;
        this.vue = vue;
        this.collection = collection;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button bouton = (Button) actionEvent.getSource();
        if (bouton.getText().equals("Se connecter")){
            if (this.modele.seConnecter(this.vue.getIdentifiant(), this.vue.getMotDePasse())){
                this.collection.setIdentifiant(this.vue.getIdentifiant());
                if (this.modele.getRole() != null && this.modele.getRole().equalsIgnoreCase("admin")) {
                    this.vue.modeAdmin();
                } else {
                    this.vue.modeAccueil();
                }
            }
            else{
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("tentative de connection échoué");
                alert.setHeaderText("Connection échoué");
                alert.setContentText("Vous n'êtes pas inscrit");
                alert.showAndWait();
                this.vue.modeConnexion();
            }
        }
    }
}
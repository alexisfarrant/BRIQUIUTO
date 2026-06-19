package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;


public class ControleurBoutonUtilisateur implements EventHandler<ActionEvent> {

    private BriquIutO app;
    private PageAdmin vue;

    public ControleurBoutonUtilisateur(PageAdmin vue, BriquIutO app){
        this.vue = vue;
        this.app = app;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.vue.modeUtilisateur();
        ObservableList<Utilisateur> listeDonnees = FXCollections.observableArrayList();
        listeDonnees.addAll(this.app.getMaConnexion().getAllUtilisateurs());
        System.out.println(listeDonnees);
        this.vue.setTableUtilisateur(listeDonnees);
    }
}

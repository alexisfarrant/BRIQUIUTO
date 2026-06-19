package fr.univorleans.iut45.briquiuto.Controleurs;


import java.util.ArrayList;
import java.util.List;

import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;


public class ControleurModeCatalogueAdmin implements EventHandler<ActionEvent> {

    private PageAdmin vue;
    private BriquIutO app;

    public ControleurModeCatalogueAdmin(PageAdmin vue, BriquIutO app){
        this.vue = vue;
        this.app = app;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.vue.setListComplete(new ArrayList<>(this.app.getMonCatalogue().getGestionnaireBoites().getAllBoites()));
        this.vue.setPageCourante(0);
        this.vue.modeCatalogue();
        ObservableList<Boite> listeDonnees = FXCollections.observableArrayList();
        List<Boite> lesBoites = new ArrayList<>();
        lesBoites.addAll(this.app.getMonCatalogue().getGestionnaireBoites().getAllBoites());
        listeDonnees.addAll(lesBoites);
        this.vue.setTableCatalogue(listeDonnees);
        this.vue.majTableau();
        
    }
}
package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;


public class ControleurBoutonCollection implements EventHandler<ActionEvent> {

    private BriquIutO vue;
    private Collection modele;

    public ControleurBoutonCollection(BriquIutO vue, Collection modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.vue.modeCollection();
        ObservableList<TableauCollection> listeDonnees = FXCollections.observableArrayList();
        listeDonnees.addAll(this.modele.getTableauCollection());
        this.vue.setTableCollection(listeDonnees);
    }
}

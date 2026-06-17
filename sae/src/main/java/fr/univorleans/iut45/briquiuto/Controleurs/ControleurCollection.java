package fr.univorleans.iut45.briquiuto.Controleurs;


import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ControleurCollection implements EventHandler<ActionEvent> {

    private Collection modeleCollection;
    private BriquIutO vue;
    private Catalogue modeleCatalogue;

    public ControleurCollection(Collection modeleCollection, Catalogue monCatalogue, BriquIutO vue){
        this.modeleCollection = modeleCollection;
        this.vue = vue;
        this.modeleCatalogue = monCatalogue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        this.modeleCollection.ajouterBoiteCollection(this.modeleCatalogue.getGestionnaireBoites().getBoiteByNum(this.vue.getTextAjouterCollection()));
    }
}

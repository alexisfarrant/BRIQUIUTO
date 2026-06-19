package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.Optional;
import javafx.scene.control.*;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.PageAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;

public class ControleurFiltreAdminCatalogue implements EventHandler<ActionEvent> {

    private PageAdmin vue;
    private Catalogue modele;

    public ControleurFiltreAdminCatalogue(PageAdmin vue, Catalogue modele){
        this.vue = vue;
        this.modele = modele;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        
    }
}

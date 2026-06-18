package fr.univorleans.iut45.briquiuto.Controleurs;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import java.util.*;

public class ControleurRecherche implements EventHandler<ActionEvent> {
    private TextField barreRecherche;
    private ComboBox<String> comboFiltres;
    private TableView<Boite> tableResultats; // Doit être <Boite>
    private Catalogue catalogue;

    public ControleurRecherche(TextField barreRecherche, ComboBox<String> comboFiltres, TableView<Boite> tableResultats, Catalogue catalogue) {
        this.barreRecherche = barreRecherche;
        this.comboFiltres = comboFiltres;
        this.tableResultats = tableResultats;
        this.catalogue = catalogue;
    }

    @Override
    public void handle(ActionEvent event) {
        String texteAChercher = barreRecherche.getText().toLowerCase().trim();
        String filtreSelectionne = comboFiltres.getValue();

        // On vide le tableau avant les nouveaux résultats
        tableResultats.getItems().clear();

        // Récupérer toutes les boîtes existantes
        Set<Boite> toutesLesBoites = this.catalogue.getGestionnaireBoites().getAllBoites(); 
        System.out.println("Taille : " + toutesLesBoites.size());
        for (Boite b : toutesLesBoites) {
            boolean correspond = false;

            if (texteAChercher.isEmpty()) {
                correspond = true;
            } else {
                switch (filtreSelectionne) {
                    case "Par Thème":
                        if (b.getTheme() != null && b.getTheme().getNomTheme() != null 
                            && b.getTheme().getNomTheme().toLowerCase().contains(texteAChercher)) {
                            correspond = true;
                        }
                        break;
                    case "Par Numéro":
                        if (String.valueOf(b.getNumBoite()).contains(texteAChercher)) {
                            correspond = true; 
                        }
                        break;
                    case "Tous":
                    default:
                        boolean nomOk = (b.getNomBoite() != null && b.getNomBoite().toLowerCase().contains(texteAChercher));
                        boolean themeOk = (b.getTheme() != null && b.getTheme().getNomTheme() != null && b.getTheme().getNomTheme().toLowerCase().contains(texteAChercher));
                        boolean numOk = String.valueOf(b.getNumBoite()).contains(texteAChercher);
                        
                        if (nomOk || themeOk || numOk) {
                            correspond = true;
                        }
                        break;
                }
            }

            if (correspond) {
                tableResultats.getItems().add(b);
            }
        }
    }
}
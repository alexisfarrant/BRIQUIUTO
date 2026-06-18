package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.Theme;
import java.util.Comparator;

public class ControleurRecherche implements EventHandler<ActionEvent> {

    private Catalogue modele;
    private BriquIutO vue;

    public ControleurRecherche(Catalogue modele, BriquIutO vue){
        this.modele = modele;
        this.vue = vue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String filtre = this.vue.getTextSelectionRecherche();
        String tri = this.vue.getTextTri();
        String value = this.vue.getTextBarreRecherche();
        ObservableList<Boite> listeDonnees = FXCollections.observableArrayList();
        switch (filtre) {
            case "Tous":
                listeDonnees.addAll(this.modele.getGestionnaireBoites().getAllBoites());
                
                break;

            case "Par Thème":
                listeDonnees.addAll(this.modele.rechercheBoiteParNomTheme(value));
                break;
            
            case "Par Brique":
                listeDonnees.addAll(this.modele.rechercheBoiteParNomPiece(value));
                break;
            
            case "Par Identifiant":
                listeDonnees.addAll(this.modele.getGestionnaireBoites().getBoiteByNum(value));
                break;
            
            case "Par Nom":
                listeDonnees.addAll(this.modele.getGestionnaireBoites().getBoiteByNomLike(value));
                break;
            
            case "Par Nombre De Pièces":
                try{
                    listeDonnees.addAll(this.modele.getGestionnaireBoites().getBoiteByNbPieces(Integer.parseInt(value)));
                } catch (NumberFormatException e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative de recherche échoué");
                    alert.setHeaderText("Recherche échoué");
                    alert.setContentText("Ceci n'est pas un nombre valide");
                    alert.showAndWait();
                }
                break;

            case "Par Année":
                try{
                    listeDonnees.addAll(this.modele.getGestionnaireBoites().getBoiteByAnnee(Integer.parseInt(value)));
                } catch (NumberFormatException e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Tentative de recherche échoué");
                    alert.setHeaderText("Recherche échoué");
                    alert.setContentText("Ceci n'est pas un nombre valide");
                    alert.showAndWait();
                }
                break;
        
            default:
                break;
        }
        switch (tri) {
            case "Par Nom":
                listeDonnees.sort(Comparator.comparing(Boite::getNomBoite));
                break;
            
            case "Par Thème":
                listeDonnees.sort(Comparator.comparing(Boite::getNomTheme));
                break;
            
            case "Par Nombre De Pièces":
                listeDonnees.sort(Comparator.comparingInt(Boite::getNbPieces));
                break;

            case "Par Année":
                listeDonnees.sort(Comparator.comparingInt(Boite::getAnnee));
                break;
        
            default:
                break;
        }
        this.vue.setTableResultats(listeDonnees);
    }
}

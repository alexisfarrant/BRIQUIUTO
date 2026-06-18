package fr.univorleans.iut45.briquiuto.Controleurs;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.Piece;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Contrôleur qui ouvre une fenêtre de débogage pour lister les pièces chargées en mémoire.
 */
public class ControleurDebugCatalogue implements EventHandler<ActionEvent> {

    private Catalogue catalogue;
    private static Stage debugStage = null; // Permet d'éviter d'ouvrir 50 fenêtres

    public ControleurDebugCatalogue(Catalogue catalogue) {
        this.catalogue = catalogue;
    }

    @Override
    public void handle(ActionEvent event) {
        // Si la fenêtre est déjà ouverte, on la ramène au premier plan
        if (debugStage != null && debugStage.isShowing()) {
            debugStage.toFront();
            return;
        }

        debugStage = new Stage();
        debugStage.setTitle("🔧 Débug - Liste des Pièces en Mémoire");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(15));
        layout.setStyle("-fx-background-color: #f4f4f4;");

        Label labelExplication = new Label("Pièces actuellement chargées dans 'gboites' :");
        labelExplication.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        // Barre de filtre rapide
        TextField tfFiltre = new TextField();
        tfFiltre.setPromptText("Filtrer par nom ou numéro...");

        TextArea taPieces = new TextArea();
        taPieces.setEditable(false);
        taPieces.setPrefSize(500, 400);
        taPieces.setStyle("-fx-font-family: 'Courier New';"); // Aligné et lisible

        // Remplissage initial du TextArea
        chargerListePieces(taPieces, "");

        // Événement de filtrage dynamique pendant la saisie
        tfFiltre.textProperty().addListener((observable, oldValue, newValue) -> {
            chargerListePieces(taPieces, newValue.trim().toLowerCase());
        });

        layout.getChildren().addAll(labelExplication, tfFiltre, taPieces);

        Scene scene = new Scene(layout, 550, 500);
        debugStage.setScene(scene);
        debugStage.show();
    }

    /**
     * Parcourt le gestionnaire de boîtes pour afficher les pièces.
     */
    private void chargerListePieces(TextArea ta, String filtre) {
        StringBuilder sb = new StringBuilder();
        int compteur = 0;

        // Boucle sur les pièces chargées en mémoire
        for (Piece piece : this.catalogue.getGestionnaireBoites().getLesPieces()) {
            String num = piece.getNumPiece();
            String nom = piece.getNomPiece();
            String categorie = (piece.getCategorie() != null) ? piece.getCategorie().getNomCat() : "Inconnue";

            // Appliquer le filtre si renseigné
            if (filtre.isEmpty() || nom.toLowerCase().contains(filtre) || num.toLowerCase().contains(filtre)) {
                sb.append(String.format("👉 Numéro : %-10s | Nom : %-30s | Catégorie : %s\n", num, nom, categorie));
                compteur++;
            }
        }

        if (compteur == 0) {
            if (this.catalogue.getGestionnaireBoites().getLesPieces().isEmpty()) {
                ta.setText("⚠️ Aucune pièce en mémoire !\n\nPensez à utiliser l'onglet 'Importer' de l'application pour charger un thème ou une boîte depuis la base de données afin de remplir le catalogue.");
            } else {
                ta.setText("Aucune pièce ne correspond à votre filtre '" + filtre + "'.");
            }
        } else {
            ta.setText("Total : " + compteur + " pièce(s) trouvée(s)\n" + "─".repeat(60) + "\n" + sb.toString());
        }
    }
}
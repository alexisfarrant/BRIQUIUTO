package fr.univorleans.iut45.briquiuto.Controleurs;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.Couleur;
import fr.univorleans.iut45.briquiuto.metier.Piece;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.LinkedHashMap;
import java.util.Map;

public class ControleurBoutonAjouterPiece implements EventHandler<ActionEvent> {

    private TextField tfNomPiece;
    private TextField tfIdCouleur;
    private Spinner<Integer> spinnerQuantite;
    private TextArea textAreaAffichage;
    private Catalogue catalogue;

    private static final Map<String, Integer> panierQuantites = new LinkedHashMap<>();
    private static final Map<String, String> panierDescriptions = new LinkedHashMap<>();

    public ControleurBoutonAjouterPiece(TextField tfNomPiece, TextField tfIdCouleur, 
                                        Spinner<Integer> spinnerQuantite, TextArea textAreaAffichage, 
                                        Catalogue catalogue) {
        this.tfNomPiece = tfNomPiece;
        this.tfIdCouleur = tfIdCouleur;
        this.spinnerQuantite = spinnerQuantite;
        this.textAreaAffichage = textAreaAffichage;
        this.catalogue = catalogue;
    }

    @Override
    public void handle(ActionEvent event) {
        String saisiePiece = this.tfNomPiece.getText().trim();
        String couleurSaisie = this.tfIdCouleur.getText().trim();
        int quantiteSaisie = this.spinnerQuantite.getValue();

        if (saisiePiece.isEmpty() || couleurSaisie.isEmpty()) {
            afficherAlerte("Champs obligatoires", "Veuillez renseigner une pièce (nom ou numéro) et une couleur.");
            return;
        }

        Piece pieceTrouvee = trouverPieceParNomOuNum(saisiePiece);
        if (pieceTrouvee == null) {
            afficherAlerte("Pièce introuvable", "Aucune pièce ne correspond à '" + saisiePiece + "' dans le catalogue chargé.");
            return;
        }

        Couleur couleurTrouvee = trouverCouleurFlexible(couleurSaisie);
        if (couleurTrouvee == null) {
            afficherAlerte("Couleur invalide", "La couleur '" + couleurSaisie + "' n'est pas répertoriée.");
            return;
        }

        String cleUnique = pieceTrouvee.getNumPiece() + "_" + couleurTrouvee.getNomCoul();

        if (panierQuantites.containsKey(cleUnique)) { //! Si la pièce avec cette couleur est déjà dans le panier, on ajoute la quantité
            int ancienneQuantite = panierQuantites.get(cleUnique);
            panierQuantites.put(cleUnique, ancienneQuantite + quantiteSaisie);
        } else {                                      //? Sinon en fait une nouvelle et on met la quantité
            panierQuantites.put(cleUnique, quantiteSaisie); 
            String desc = String.format("%s|%s|%s", 
                    pieceTrouvee.getNomPiece(), pieceTrouvee.getNumPiece(), couleurTrouvee.getNomCoul());
            panierDescriptions.put(cleUnique, desc);
        }

        mettreAJourTextArea();

        this.tfNomPiece.clear();
        this.tfIdCouleur.clear();
        this.spinnerQuantite.getValueFactory().setValue(1);
        this.tfNomPiece.requestFocus();
    }

    private Piece trouverPieceParNomOuNum(String saisie) {
        String cibleNettoyee = saisie.toLowerCase().replaceAll("\\s+", "");

        for (Piece piece : this.catalogue.getGestionnaireBoites().getLesPieces()) {
            String numPiece = piece.getNumPiece().toLowerCase().trim();
            String nomPieceNettoye = piece.getNomPiece().toLowerCase().replaceAll("\\s+", "");

            if (numPiece.equals(cibleNettoyee) || nomPieceNettoye.equals(cibleNettoyee)) {
                return piece;
            }
        }
        return null;
    }

    private Couleur trouverCouleurFlexible(String couleurSaisie) {
        String cible = couleurSaisie.toLowerCase().replaceAll("\\s+", "");
        if (this.catalogue.getLesCouleurs() != null) {
            for (Couleur couleur : this.catalogue.getLesCouleurs()) {
                String nomRef = couleur.getNomCoul().toLowerCase().replaceAll("\\s+", "");
                if (nomRef.equals(cible)) {
                    return couleur;
                }
            }
        }
        return null;
    }

    private void mettreAJourTextArea() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : panierQuantites.entrySet()) {
            String cle = entry.getKey();
            int quantiteTotale = entry.getValue();
            String descriptionBrique = panierDescriptions.get(cle);

            sb.append(descriptionBrique)
              .append("|")
              .append(quantiteTotale)
              .append("\n");
        }
        this.textAreaAffichage.setText(sb.toString());
    }

    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static Map<String, Integer> getPanierQuantites() {
        return panierQuantites;
    }

    public static Map<String, String> getPanierDescriptions() {
        return panierDescriptions;
    }
}
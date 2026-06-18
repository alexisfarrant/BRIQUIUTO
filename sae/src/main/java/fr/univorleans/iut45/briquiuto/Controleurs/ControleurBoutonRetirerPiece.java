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

import java.util.Map;

public class ControleurBoutonRetirerPiece implements EventHandler<ActionEvent> {

    private TextField tfNomPiece;
    private TextField tfIdCouleur;
    private Spinner<Integer> spinnerQuantite;
    private TextArea textAreaAffichage;
    private Catalogue catalogue;

    public ControleurBoutonRetirerPiece(TextField tfNomPiece, TextField tfIdCouleur, 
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
        Map<String, Integer> panierQ = ControleurBoutonAjouterPiece.getPanierQuantites();
        Map<String, String> panierD = ControleurBoutonAjouterPiece.getPanierDescriptions();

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

        if (quantiteSaisie <= 0) {
            afficherAlerte("Quantité invalide", "La quantité à retirer doit être supérieure à zéro.");
            return;
        }
        
        String cleUnique = pieceTrouvee.getNumPiece() + "_" + couleurTrouvee.getNomCoul();

        if (!panierQ.containsKey(cleUnique)) {
            afficherAlerte("Pièce non présente", "La pièce '" + pieceTrouvee.getNomPiece() + "' de couleur '" + couleurTrouvee.getNomCoul() + "' n'est pas présente dans le panier.");
            return;
        }

        int ancienneQuantite = panierQ.get(cleUnique);
        int nouvelleQuantite = ancienneQuantite - quantiteSaisie;

        if (nouvelleQuantite <= 0) {
            panierQ.remove(cleUnique);
            panierD.remove(cleUnique);
        } else {
            panierQ.put(cleUnique, nouvelleQuantite);
        }

        mettreAJourTextArea(panierQ, panierD);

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

    private void mettreAJourTextArea(Map<String, Integer> panierQ, Map<String, String> panierD) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : panierQ.entrySet()) {
            String cle = entry.getKey();
            int quantiteTotale = entry.getValue();
            String descriptionBrique = panierD.get(cle);

            sb.append(descriptionBrique)
              .append(" | Quantité : ")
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
}
package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Spinner;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.Couleur;

public class ControleurBoutonSupprimerPiece implements EventHandler<ActionEvent> {

    private TextField textFieldNomPiece;
    private TextField textFieldIdCoul;
    private Spinner<Integer> spinnerQuantite;
    private TextArea textAreaLesPieces;
    private Catalogue catalogue;

    public ControleurBoutonSupprimerPiece(TextField textFieldNomPiece, TextField textFieldIdCoul, Spinner<Integer> spinnerQuantite, TextArea textAreaLesPieces, Catalogue catalogue) {
        this.textFieldNomPiece = textFieldNomPiece;
        this.textFieldIdCoul = textFieldIdCoul;
        this.spinnerQuantite = spinnerQuantite;
        this.textAreaLesPieces = textAreaLesPieces;
        this.catalogue = catalogue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String saisiePiece = this.textFieldNomPiece.getText().trim();
        String saisieCoul = this.textFieldIdCoul.getText().trim();

        if (saisiePiece.isEmpty() || saisieCoul.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Avertissement");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez remplir le numéro de pièce et l'ID de la couleur à supprimer.");
            alert.showAndWait();
            return;
        }

        if (!saisiePiece.matches("\\d+") || !saisieCoul.matches("\\d+")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur de saisie");
            alert.setHeaderText(null);
            alert.setContentText("Les champs doivent contenir uniquement des chiffres.");
            alert.showAndWait();
            return;
        }

        String numPieceFormate = String.format("%20s", saisiePiece).replace(' ', '0');
        String nomPiece = this.catalogue.getNomPieceByNum(numPieceFormate);
        
        String pieceAffichage;
        if (nomPiece != null) {
            pieceAffichage = nomPiece;
        } else {
            String numSansZeros = numPieceFormate.replaceFirst("^0+", "");
            if (numSansZeros.isEmpty()) {
                numSansZeros = "0";
            }
            pieceAffichage = "Piece inconnue (" + numSansZeros + ")";
        }

        int idCoul = Integer.parseInt(saisieCoul);
        String nomCouleur = "Couleur inconnue";
        for (Couleur c : this.catalogue.getGestionnaireBoites().getLesCouleurs()) {
            if (c.getIdCoul() == idCoul) {
                nomCouleur = c.getNomCoul();
                break;
            }
        }

        int quantiteASupprimer = this.spinnerQuantite.getValue();
        String prefixeRecherche = "Pièce : " + pieceAffichage + ", Couleur : " + nomCouleur + ", Quantité : ";
        String texteActuel = this.textAreaLesPieces.getText();
        boolean pieceTrouvee = false;

        if (!texteActuel.isEmpty()) {
            String[] lignes = texteActuel.split("\n");
            StringBuilder nouveauTexte = new StringBuilder();

            for (String column : lignes) {
                if (column.startsWith(prefixeRecherche)) {
                    pieceTrouvee = true;
                    String ancienneQuantiteStr = column.substring(prefixeRecherche.length()).trim();
                    int ancienneQuantite = Integer.parseInt(ancienneQuantiteStr);
                    int quantiteTotale = ancienneQuantite - quantiteASupprimer;
                    
                    if (quantiteTotale > 0) {
                        nouveauTexte.append(prefixeRecherche).append(quantiteTotale).append("\n");
                    }
                } else if (!column.trim().isEmpty()) {
                    nouveauTexte.append(column).append("\n");
                }
            }
            
            this.textAreaLesPieces.setText(nouveauTexte.toString());
        }

        if (!pieceTrouvee) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Information");
            alert.setHeaderText(null);
            alert.setContentText("Cette pièce avec cette couleur n'est pas dans la liste.");
            alert.showAndWait();
        }

        this.textFieldNomPiece.clear();
        this.textFieldIdCoul.clear();
        this.spinnerQuantite.getValueFactory().setValue(1);
    }
}
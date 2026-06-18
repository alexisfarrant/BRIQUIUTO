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
            alert.setContentText("Veuillez remplir le nom de la pièce et le nom de la couleur à supprimer.");
            alert.showAndWait();
            return;
        }

        String numPieceTrouve = this.catalogue.getNumPieceByNom(saisiePiece);
        String pieceAffichage;

        if (numPieceTrouve != null) {
            String nomOfficiel = this.catalogue.getNomPieceByNum(numPieceTrouve);
            String numNettoye = numPieceTrouve.replaceFirst("^0+", "");
            if (numNettoye.isEmpty()) {
                numNettoye = "0";
            }
            pieceAffichage = nomOfficiel + " (" + numNettoye + ")";
        } else {
            if (saisiePiece.matches("\\d+")) {
                String numSansZeros = saisiePiece.replaceFirst("^0+", "");
                if (numSansZeros.isEmpty()) {
                    numSansZeros = "0";
                }
                pieceAffichage = "Piece inconnue (" + numSansZeros + ")";
            } else {
                pieceAffichage = saisiePiece;
            }
        }

        String nomCouleurAffichage = null;
        for (Couleur c : this.catalogue.getGestionnaireBoites().getLesCouleurs()) {
            if (c.getNomCoul().equalsIgnoreCase(saisieCoul)) {
                nomCouleurAffichage = c.getNomCoul();
                break;
            }
        }
        if (nomCouleurAffichage == null) {
            nomCouleurAffichage = saisieCoul;
        }

        int quantiteASupprimer = this.spinnerQuantite.getValue();
        String prefixeRecherche = "Pièce : " + pieceAffichage + ", Couleur : " + nomCouleurAffichage + ", Quantité : ";
        String texteActuel = this.textAreaLesPieces.getText();
        boolean pieceTrouvee = false;

        if (!texteActuel.isEmpty()) {
            String[] lignes = texteActuel.split("\n");
            StringBuilder nouveauTexte = new StringBuilder();

            for (String ligne : lignes) {
                if (ligne.startsWith(prefixeRecherche)) {
                    pieceTrouvee = true;
                    String ancienneQuantiteStr = ligne.substring(prefixeRecherche.length()).trim();
                    int ancienneQuantite = Integer.parseInt(ancienneQuantiteStr);
                    int quantiteTotale = ancienneQuantite - quantiteASupprimer;
                    
                    if (quantiteTotale > 0) {
                        nouveauTexte.append(prefixeRecherche).append(quantiteTotale).append("\n");
                    }
                } else if (!ligne.trim().isEmpty()) {
                    nouveauTexte.append(ligne).append("\n");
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
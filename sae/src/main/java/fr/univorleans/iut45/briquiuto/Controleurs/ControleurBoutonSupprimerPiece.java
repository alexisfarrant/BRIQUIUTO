package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Spinner;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;

public class ControleurBoutonSupprimerPiece implements EventHandler<ActionEvent> {

    private TextField textFieldNomPiece;
    private Spinner<Integer> spinnerQuantite;
    private TextArea textAreaLesPieces;
    private Catalogue catalogue;

    public ControleurBoutonSupprimerPiece(TextField textFieldNomPiece, Spinner<Integer> spinnerQuantite, TextArea textAreaLesPieces, Catalogue catalogue) {
        this.textFieldNomPiece = textFieldNomPiece;
        this.spinnerQuantite = spinnerQuantite;
        this.textAreaLesPieces = textAreaLesPieces;
        this.catalogue = catalogue;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String saisiePiece = this.textFieldNomPiece.getText().trim();

        if (saisiePiece.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Avertissement");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez entrer le numéro de la pièce à supprimer.");
            alert.showAndWait();
            return;
        }

        if (!saisiePiece.matches("\\d+")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Erreur de saisie");
            alert.setHeaderText(null);
            alert.setContentText("Le numéro de la pièce doit être composé uniquement de chiffres.");
            alert.showAndWait();
            return;
        }

        String numPieceFormate = String.format("%20s", saisiePiece).replace(' ', '0');
        String nomPiece = this.catalogue.getNomPieceByNum(numPieceFormate);
        if (nomPiece == null) {
            nomPiece = "Nom inconnu";
        }

        int quantiteASupprimer = this.spinnerQuantite.getValue();
        String prefixeRecherche = "Numéro : " + numPieceFormate + " (" + nomPiece + "), Quantité : ";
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
            alert.setContentText("Cette pièce n'est pas présente dans la liste.");
            alert.showAndWait();
        }

        this.textFieldNomPiece.clear();
        this.spinnerQuantite.getValueFactory().setValue(1);
    }
}
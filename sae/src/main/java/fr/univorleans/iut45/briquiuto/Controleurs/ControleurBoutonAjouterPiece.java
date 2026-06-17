package fr.univorleans.iut45.briquiuto.Controleurs;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Spinner;

public class ControleurBoutonAjouterPiece implements EventHandler<ActionEvent> {

    private TextField textFieldNomPiece;
    private Spinner<Integer> spinnerQuantite;
    private TextArea textAreaLesPieces;

    public ControleurBoutonAjouterPiece(TextField textFieldNomPiece, Spinner<Integer> spinnerQuantite, TextArea textAreaLesPieces) {
        this.textFieldNomPiece = textFieldNomPiece;
        this.spinnerQuantite = spinnerQuantite;
        this.textAreaLesPieces = textAreaLesPieces;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String saisiePiece = this.textFieldNomPiece.getText().trim();

        if (saisiePiece.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Avertissement");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez entrer le numéro de la pièce.");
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

        int nouvelleQuantite = this.spinnerQuantite.getValue();
        String prefixeRecherche = "Numéro de la pièce : " + saisiePiece + ", Quantité : ";
        String texteActuel = this.textAreaLesPieces.getText();
        boolean pieceTrouvee = false;
        
        if (!texteActuel.isEmpty()) {
            String[] lignes = texteActuel.split("\n");
            StringBuilder nouveauTexte = new StringBuilder();

            for (String ligne : lignes) {
                if (ligne.startsWith(prefixeRecherche)) {
                    String ancienneQuantiteStr = ligne.substring(prefixeRecherche.length()).trim();
                    int ancienneQuantite = Integer.parseInt(ancienneQuantiteStr);
                    int quantiteTotale = ancienneQuantite + nouvelleQuantite;
                    
                    nouveauTexte.append(prefixeRecherche).append(quantiteTotale).append("\n");
                    pieceTrouvee = true;
                } else if (!ligne.trim().isEmpty()) {
                    nouveauTexte.append(ligne).append("\n");
                }
            }
            
            if (pieceTrouvee) {
                this.textAreaLesPieces.setText(nouveauTexte.toString());
            }
        }

        if (!pieceTrouvee) {
            this.textAreaLesPieces.appendText(prefixeRecherche + nouvelleQuantite + "\n");
        }

        this.textFieldNomPiece.clear();
        this.spinnerQuantite.getValueFactory().setValue(1);
    }
}
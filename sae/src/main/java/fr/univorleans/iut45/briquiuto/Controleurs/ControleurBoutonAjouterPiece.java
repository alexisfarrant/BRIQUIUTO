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
        if (this.textFieldNomPiece.getText().trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Avertissement");
            alert.setHeaderText(null);
            alert.setContentText("Veuillez entrer le nom de la pièce.");
            alert.showAndWait();
            return;
        }

        String nomPiece = this.textFieldNomPiece.getText().trim();
        int nouvelleQuantite = this.spinnerQuantite.getValue();
        
        String prefixeRecherche = "Nom de la pièce : " + nomPiece + ", Quantité : ";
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
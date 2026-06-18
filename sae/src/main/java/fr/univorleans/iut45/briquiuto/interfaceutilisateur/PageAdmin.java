package fr.univorleans.iut45.briquiuto.interfaceutilisateur;

import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PageAdmin extends BorderPane {
    private BriquIutO app;
    private TableView<Boite> tableAdminCatalogue;
    private TextField barreRechercheAdmin;
    private Label lblPage;
    private Button btnPrecedent;
    private Button btnSuivant;
    private List<Boite> listeComplete = new ArrayList<>();
    private int pageCourante = 0;
    private static final int TAILLE_PAGE = 10;

    public PageAdmin(BriquIutO app) {
        this.app = app;
        this.modeMenu();
    }
    
    public void modeMenu() {
        this.setCenter(this.pageMenu());
    }

    public void modeCatalogue() {
        if (this.app.getMonCatalogue() != null && this.app.getMonCatalogue().getGestionnaireBoites().getAllBoites() != null) {
            this.listeComplete = new ArrayList<>(this.app.getMonCatalogue().getGestionnaireBoites().getAllBoites());
        }
        this.pageCourante = 0;
        
        this.setCenter(this.pageCatalogue());
        this.majPagination();
    }

    private GridPane pageMenu() {
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(40);
        gridPane.setVgap(40);
        gridPane.setPadding(new Insets(30));

        int taillePoliceBouton = 22;
        String styleNormal = "-fx-background-color: #ffffff; -fx-border-color: #4A90E2; -fx-border-width: 4px; -fx-border-radius: 10px; -fx-background-radius: 10px; -fx-padding: 20px;";
        String styleSurvole = "-fx-background-color: #EBF3FC; -fx-border-color: #357ABD; -fx-border-width: 4px; -fx-border-radius: 10px; -fx-background-radius: 10px; -fx-padding: 20px;";

        Text titreAdmin = new Text("Espace Administration");
        titreAdmin.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 32px; -fx-font-weight: bold; -fx-fill: #2C3E50;");
        gridPane.add(titreAdmin, 0, 0, 3, 1); 
        GridPane.setMargin(titreAdmin, new Insets(0, 0, 20, 0));

        Button btnUtilisateurs = new Button();
        VBox contentUtilisateurs = new VBox(15);
        contentUtilisateurs.setAlignment(Pos.CENTER);
        ImageView imgUsers = new ImageView("file:img/juge.jpg"); 
        imgUsers.setFitHeight(100); imgUsers.setPreserveRatio(true);
        Text txtUsers = new Text("Gérer les\nUtilisateurs");
        txtUsers.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        txtUsers.setTextAlignment(TextAlignment.CENTER);
        contentUtilisateurs.getChildren().addAll(imgUsers, txtUsers);
        btnUtilisateurs.setGraphic(contentUtilisateurs);
        btnUtilisateurs.setStyle(styleNormal);
        btnUtilisateurs.setOnMouseEntered(e -> btnUtilisateurs.setStyle(styleSurvole));
        btnUtilisateurs.setOnMouseExited(e -> btnUtilisateurs.setStyle(styleNormal));

        Button btnCatalogue = new Button();
        VBox contentCatalogue = new VBox(15);
        contentCatalogue.setAlignment(Pos.CENTER);
        ImageView imgCatalog = new ImageView("file:img/logoModif.png"); 
        imgCatalog.setFitHeight(100); imgCatalog.setPreserveRatio(true);
        Text txtCatalog = new Text("Modérer le\nCatalogue");
        txtCatalog.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        txtCatalog.setTextAlignment(TextAlignment.CENTER);
        contentCatalogue.getChildren().addAll(imgCatalog, txtCatalog);
        btnCatalogue.setGraphic(contentCatalogue);
        btnCatalogue.setStyle(styleNormal);
        btnCatalogue.setOnMouseEntered(e -> btnCatalogue.setStyle(styleSurvole));
        btnCatalogue.setOnMouseExited(e -> btnCatalogue.setStyle(styleNormal));

        btnCatalogue.setOnAction(e -> this.modeCatalogue());


        Button btnStats = new Button();
        VBox contentStats = new VBox(15);
        contentStats.setAlignment(Pos.CENTER);
        ImageView imgStats = new ImageView("file:img/logoStats.png"); 
        imgStats.setFitHeight(100); imgStats.setPreserveRatio(true);
        Text txtStats = new Text("Statistiques\n& Logs");
        txtStats.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        txtStats.setTextAlignment(TextAlignment.CENTER);
        contentStats.getChildren().addAll(imgStats, txtStats);
        btnStats.setGraphic(contentStats);
        btnStats.setStyle(styleNormal);
        btnStats.setOnMouseEntered(e -> btnStats.setStyle(styleSurvole));
        btnStats.setOnMouseExited(e -> btnStats.setStyle(styleNormal));

        gridPane.add(btnUtilisateurs, 0, 1);
        gridPane.add(btnCatalogue, 1, 1);
        gridPane.add(btnStats, 2, 1);

        return gridPane;
    }

    public void chargerDonnees() {
}


    private GridPane pageCatalogue() {
        String styleBoutonNormal = "-fx-font-weight: bold; -fx-background-color: #F47A13; -fx-text-fill: white;";
        String styleBoutonSurvole = "-fx-font-weight: bold; -fx-background-color: #ececec; -fx-text-fill: #F47A13;";

        GridPane laPage = new GridPane();
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(30));
        laPage.setVgap(20);
        laPage.setHgap(10);
        laPage.setStyle("-fx-font-size: 30px;");


        Button btnRetour = new Button("◀ Retour au Menu");
        btnRetour.setStyle("-fx-background-color: #6C757D; -fx-text-fill: white; -fx-font-size: 18px;");
        btnRetour.setOnAction(e -> this.modeMenu());
        laPage.add(btnRetour, 0, 0);

        Text titre = new Text("Modération du Catalogue");
        titre.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(titre, 0, 1, 2, 1);


        HBox zoneRecherche = new HBox(10);
        zoneRecherche.setAlignment(Pos.CENTER_LEFT);
        this.barreRechercheAdmin = new TextField();
        this.barreRechercheAdmin.setPromptText("Rechercher une boîte...");
        this.barreRechercheAdmin.setPrefWidth(400);
        Button btnFiltrer = new Button("Filtrer");
        btnFiltrer.setStyle(styleBoutonNormal);
        zoneRecherche.getChildren().addAll(this.barreRechercheAdmin, btnFiltrer);
        laPage.add(zoneRecherche, 0, 2);

        this.tableAdminCatalogue = new TableView<>();
        TableColumn<Boite, Integer> colonneId = new TableColumn<>("Id");
        colonneId.setCellValueFactory(new PropertyValueFactory<>("numBoite"));
        colonneId.setPrefWidth(80);
        TableColumn<Boite, String> colonneNom = new TableColumn<>("Nom");
        colonneNom.setCellValueFactory(new PropertyValueFactory<>("nomBoite"));
        colonneNom.setPrefWidth(150);
        TableColumn<Boite, String> colonneTheme = new TableColumn<>("Thème");
        colonneTheme.setCellValueFactory(new PropertyValueFactory<>("nomTheme"));
        colonneTheme.setPrefWidth(100);
        TableColumn<Boite, String> colonneNbPiece = new TableColumn<>("Pièces");
        colonneNbPiece.setCellValueFactory(new PropertyValueFactory<>("nombrePieces"));
        colonneNbPiece.setPrefWidth(50);
        TableColumn<Boite, String> colonneAnnee = new TableColumn<>("Année");
        colonneAnnee.setCellValueFactory(new PropertyValueFactory<>("strAnnee"));
        colonneAnnee.setPrefWidth(50);

        String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
        String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";
        colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneTheme.setStyle(styleBlanc);
        colonneNbPiece.setStyle(styleOrangePastel);
        colonneAnnee.setStyle(styleBlanc);

        this.tableAdminCatalogue.getColumns().addAll(colonneId, colonneNom, colonneTheme, colonneNbPiece, colonneAnnee);
        this.tableAdminCatalogue.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        this.tableAdminCatalogue.setPlaceholder(new Label("Aucune boîte disponible."));
        this.tableAdminCatalogue.setPrefHeight(350);
        this.tableAdminCatalogue.setPrefWidth(1500);
        laPage.add(this.tableAdminCatalogue, 0, 3, 2, 1);

        HBox barrePagination = new HBox(20);
        barrePagination.setAlignment(Pos.CENTER);
        this.btnPrecedent = new Button("◀ Précédent");
        this.lblPage = new Label("Page 1 / 1");
        this.btnSuivant = new Button("Suivant ▶");
        
        this.btnPrecedent.setStyle("-fx-font-size: 18px;");
        this.btnSuivant.setStyle("-fx-font-size: 18px;");
        this.lblPage.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.btnPrecedent.setOnAction(e -> { if (pageCourante > 0) { pageCourante--; majPagination(); } });
        this.btnSuivant.setOnAction(e -> {
            int maxPage = (int) Math.ceil((double) listeComplete.size() / TAILLE_PAGE) - 1;
            if (pageCourante < maxPage) { pageCourante++; majPagination(); }
        });

        barrePagination.getChildren().addAll(this.btnPrecedent, this.lblPage, this.btnSuivant);
        laPage.add(barrePagination, 0, 4, 2, 1);

        HBox zoneActions = new HBox(20);
        zoneActions.setAlignment(Pos.CENTER_LEFT);
        
        Button btnModifier = new Button("✏ Modifier");
        Button btnSupprimer = new Button("❌ Supprimer");
        btnModifier.setStyle(styleBoutonNormal);
        btnSupprimer.setStyle("-fx-font-weight: bold; -fx-background-color: #D9534F; -fx-text-fill: white;");


        btnModifier.setOnAction(e -> {
            Boite selectionnee = this.tableAdminCatalogue.getSelectionModel().getSelectedItem();
            if (selectionnee != null) {
                System.out.println("Modifier la boîte : " + selectionnee.getNomBoite());
            } else {
                afficherAlerte("Sélection requise", "Veuillez sélectionner une boîte à modifier.");
            }
        });

        btnSupprimer.setOnAction(e -> {
            Boite selectionnee = this.tableAdminCatalogue.getSelectionModel().getSelectedItem();
            if (selectionnee != null) {
                Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                confirmation.setTitle("Confirmation");
                confirmation.setHeaderText("Supprimer la boîte : " + selectionnee.getNomBoite() + " ?");
                confirmation.setContentText("Cette action supprimera définitivement la boîte du catalogue.");
                
                Optional<ButtonType> result = confirmation.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    this.app.getMonCatalogue().getGestionnaireBoites().getAllBoites().remove(selectionnee);
                    this.listeComplete.remove(selectionnee);
                    majPagination();
                }
            } else {
                afficherAlerte("Sélection requise", "Veuillez sélectionner une boîte à supprimer.");
            }
        });

        zoneActions.getChildren().addAll(btnModifier, btnSupprimer);
        laPage.add(zoneActions, 0, 5, 2, 1);

        return laPage;
    }

    private void majPagination() {
        int totalBoites = listeComplete.size();
        int maxPage = (int)  (totalBoites / TAILLE_PAGE - 1);
        if (maxPage < 0) maxPage = 0;

        if (pageCourante > maxPage) pageCourante = maxPage;
        if (pageCourante < 0) pageCourante = 0;

        int indexDebut = pageCourante * TAILLE_PAGE;
        int indexFin = Math.min(indexDebut + TAILLE_PAGE, totalBoites);

        this.tableAdminCatalogue.getItems().clear();
        if (indexDebut < totalBoites) {
            this.tableAdminCatalogue.getItems().addAll(listeComplete.subList(indexDebut, indexFin));
        }

        this.lblPage.setText("Page " + (pageCourante + 1) + " / " + (maxPage + 1));
        this.btnPrecedent.setDisable(pageCourante == 0);
        this.btnSuivant.setDisable(pageCourante >= maxPage);
    }

    private void afficherAlerte(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle(titre); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
}
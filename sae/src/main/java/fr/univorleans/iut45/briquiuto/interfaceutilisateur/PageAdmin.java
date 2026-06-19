package fr.univorleans.iut45.briquiuto.interfaceutilisateur;

import fr.univorleans.iut45.briquiuto.Controleurs.ControleurBoutonModifierBoite;
import fr.univorleans.iut45.briquiuto.Controleurs.ControleurBoutonModifierCatalogue;
import fr.univorleans.iut45.briquiuto.Controleurs.ControleurBoutonSupprimerCatalogue;
import fr.univorleans.iut45.briquiuto.Controleurs.ControleurBoutonSupprimerUtilisateur;
import fr.univorleans.iut45.briquiuto.Controleurs.ControleurBoutonUtilisateur;
import fr.univorleans.iut45.briquiuto.Controleurs.ControleurModeCatalogueAdmin;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import fr.univorleans.iut45.briquiuto.accesDonnees.Utilisateur;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.ContenuPiece;
import fr.univorleans.iut45.briquiuto.metier.Figurine;
import fr.univorleans.iut45.briquiuto.metier.Piece;
import javafx.collections.ObservableList;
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
    private TableView<Utilisateur> tableUtilisateur;
    private TableView<ContenuPiece> tablePiece;
    private TableView<Figurine> tableFigurine;
    private TableView<Boite> tableBoite;
    private Boite boiteSelectionnee;
    private static final int TAILLE_PAGE = 10;

    public PageAdmin(BriquIutO app) {
        this.app = app;
        this.modeMenu();
    }
    
    public void modeMenu() {
        this.setCenter(this.pageMenu());
    }

    public void modeCatalogue() {
        this.setCenter(this.pageCatalogue());
        this.majTableau();
    }

    public void modeUtilisateur() {
        this.setCenter(this.pageUtilisateurs());
    }

    public void modeModifier(Boite boite){
        this.setCenter(this.pageModification(boite));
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
        ImageView imgUsers = new ImageView("file:img/juge.png"); 
        imgUsers.setFitHeight(100); imgUsers.setPreserveRatio(true);
        Text txtUsers = new Text("Gérer les\nUtilisateurs");
        txtUsers.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        txtUsers.setTextAlignment(TextAlignment.CENTER);
        contentUtilisateurs.getChildren().addAll(imgUsers, txtUsers);
        btnUtilisateurs.setGraphic(contentUtilisateurs);
        btnUtilisateurs.setStyle(styleNormal);
        btnUtilisateurs.setOnMouseEntered(e -> btnUtilisateurs.setStyle(styleSurvole));
        btnUtilisateurs.setOnMouseExited(e -> btnUtilisateurs.setStyle(styleNormal));
        btnUtilisateurs.setOnAction(new ControleurBoutonUtilisateur(this, this.app));

        Button btnCatalogue = new Button();
        VBox contentCatalogue = new VBox(15);
        contentCatalogue.setAlignment(Pos.CENTER);
        ImageView imgCatalog = new ImageView("file:img/catalogueLego.jpg"); 
        imgCatalog.setFitHeight(100); imgCatalog.setPreserveRatio(true);
        Text txtCatalog = new Text("Gérer le\nCatalogue");
        txtCatalog.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        txtCatalog.setTextAlignment(TextAlignment.CENTER);
        contentCatalogue.getChildren().addAll(imgCatalog, txtCatalog);
        btnCatalogue.setGraphic(contentCatalogue);
        btnCatalogue.setStyle(styleNormal);
        btnCatalogue.setOnMouseEntered(e -> btnCatalogue.setStyle(styleSurvole));
        btnCatalogue.setOnMouseExited(e -> btnCatalogue.setStyle(styleNormal));

        btnCatalogue.setOnAction(new ControleurModeCatalogueAdmin(this, this.app));

        gridPane.add(btnUtilisateurs, 0, 1);
        gridPane.add(btnCatalogue, 1, 1);

        return gridPane;
    }

    public void chargerDonnees() {
    }

    public GridPane pageModification(Boite boite){
        String styleNormal = "-fx-font-weight: bold; -fx-background-color: #F47A13; -fx-text-fill: white;";
        String styleSurvole = "-fx-font-weight: bold; -fx-background-color: #ececec; -fx-text-fill: #F47A13;";

        GridPane laPage = new GridPane();
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(30));
        laPage.setVgap(20);
        laPage.setHgap(10);

        Text titre = new Text("Boite : " + boite.getNomBoite());
        titre.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(titre, 0, 1);


        // section 
        Text textPiece = new Text("Toutes les pieces : ");
        textPiece.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(textPiece, 0, 2);

        this.tablePiece = new TableView<>();
        this.tablePiece.setPrefWidth(600);
        this.tablePiece.setPrefHeight(200);
        
        TableColumn<ContenuPiece, Integer> colonneId = new TableColumn<>("Id");
        colonneId.setCellValueFactory(new PropertyValueFactory<>("num"));
        colonneId.setPrefWidth(200);
        TableColumn<ContenuPiece, String> colonneNom = new TableColumn<>("Nom");
        colonneNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colonneNom.setPrefWidth(200);
        TableColumn<ContenuPiece, String> colonneCouleur = new TableColumn<>("Couleur");
        colonneCouleur.setCellValueFactory(new PropertyValueFactory<>("nomCouleur"));
        colonneCouleur.setPrefWidth(200);
        String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
        String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";

        colonneId.setStyle(styleBlanc);
        colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneCouleur.setStyle(styleBlanc);

        this.tablePiece.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }" 
        );
        this.tablePiece.getStylesheets().add(
        "data:text/css," +
        ".table-row-cell:selected .table-cell { " +
        "    -fx-text-fill: #F47A13; " +
        "    -fx-font-weight: bold; " +
        "}" +
        ".table-view:focused .table-row-cell:focused { " +
        "    -fx-background-insets: 0; " +
        "    -fx-background-radius: 0; " +
        "}"
        );
        this.tablePiece.getColumns().addAll(colonneId, colonneNom, colonneCouleur);
        this.tablePiece.setPlaceholder(new Label("Aucune Piece"));
        laPage.add(this.tablePiece, 1, 2);

        Button boutonAjouterPiece = new Button("Ajouter Pièce");
        boutonAjouterPiece.setPrefWidth(300);
        boutonAjouterPiece.setPrefHeight(60);
        boutonAjouterPiece.setStyle(styleNormal);

        boutonAjouterPiece.setOnMouseEntered(e -> boutonAjouterPiece.setStyle(styleSurvole));
        boutonAjouterPiece.setOnMouseExited(e -> boutonAjouterPiece.setStyle(styleNormal));
        boutonAjouterPiece.setOnAction(new ControleurBoutonModifierBoite(this, this.app.getMonCatalogue()));
        laPage.add(boutonAjouterPiece, 2, 2);

        //fin section

        // section 
        Text textFigurine = new Text("Toutes les figurines : ");
        textFigurine.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(textFigurine, 0, 3);

        this.tableFigurine = new TableView<>();
        this.tableFigurine.setPrefWidth(600);
        this.tableFigurine.setPrefHeight(200);
        
        TableColumn<Figurine, Integer> colonneIdFig = new TableColumn<>("Id");
        colonneIdFig.setCellValueFactory(new PropertyValueFactory<>("idFig"));
        colonneIdFig.setPrefWidth(300);
        TableColumn<Figurine, String> colonneNomFig = new TableColumn<>("Nom");
        colonneNomFig.setCellValueFactory(new PropertyValueFactory<>("nomFig"));
        colonneNomFig.setPrefWidth(300);

        colonneIdFig.setStyle(styleBlanc);
        colonneNomFig.setStyle(styleOrangePastel + " -fx-font-weight: bold;");

        this.tableFigurine.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }" 
        );
        this.tableFigurine.getStylesheets().add(
        "data:text/css," +
        ".table-row-cell:selected .table-cell { " +
        "    -fx-text-fill: #F47A13; " +
        "    -fx-font-weight: bold; " +
        "}" +
        ".table-view:focused .table-row-cell:focused { " +
        "    -fx-background-insets: 0; " +
        "    -fx-background-radius: 0; " +
        "}"
        );
        this.tableFigurine.getColumns().addAll(colonneIdFig, colonneNomFig);
        this.tableFigurine.setPlaceholder(new Label("Aucune Figurine"));
        laPage.add(this.tableFigurine, 1, 3);

        Button boutonAjouterFigurine = new Button("Ajouter Figurine");
        boutonAjouterFigurine.setPrefWidth(300);
        boutonAjouterFigurine.setPrefHeight(60);
        boutonAjouterFigurine.setStyle(styleNormal);

        boutonAjouterFigurine.setOnMouseEntered(e -> boutonAjouterFigurine.setStyle(styleSurvole));
        boutonAjouterFigurine.setOnMouseExited(e -> boutonAjouterFigurine.setStyle(styleNormal));
        boutonAjouterFigurine.setOnAction(new ControleurBoutonModifierBoite(this, this.app.getMonCatalogue()));
        laPage.add(boutonAjouterFigurine, 2, 3);

        //fin section

        // section 
        Text textBoite = new Text("Toutes les boites : ");
        textBoite.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(textBoite, 0, 4);

        this.tableBoite = new TableView<>();
        this.tableBoite.setPrefWidth(600);
        this.tableBoite.setPrefHeight(200);
        
        TableColumn<Boite, Integer> colonneIdBoite = new TableColumn<>("Id");
        colonneIdBoite.setCellValueFactory(new PropertyValueFactory<>("numBoite"));
        colonneIdBoite.setPrefWidth(200);
        TableColumn<Boite, String> colonneNomBoite = new TableColumn<>("Nom");
        colonneNomBoite.setCellValueFactory(new PropertyValueFactory<>("nomBoite"));
        colonneNomBoite.setPrefWidth(200);
        TableColumn<Boite, String> colonneNbPieces = new TableColumn<>("Nombres de pieces");
        colonneNbPieces.setCellValueFactory(new PropertyValueFactory<>("nbPieces"));
        colonneNbPieces.setPrefWidth(200);


        colonneIdBoite.setStyle(styleBlanc);
        colonneNomBoite.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneNbPieces.setStyle(styleBlanc);

        this.tableBoite.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }" 
        );
        this.tableBoite.getStylesheets().add(
        "data:text/css," +
        ".table-row-cell:selected .table-cell { " +
        "    -fx-text-fill: #F47A13; " +
        "    -fx-font-weight: bold; " +
        "}" +
        ".table-view:focused .table-row-cell:focused { " +
        "    -fx-background-insets: 0; " +
        "    -fx-background-radius: 0; " +
        "}"
        );
        this.tableBoite.getColumns().addAll(colonneIdBoite, colonneNomBoite, colonneNbPieces);
        this.tableBoite.setPlaceholder(new Label("Aucune Boite"));
        laPage.add(this.tableBoite, 1, 4);

        Button boutonAjouterBoite = new Button("Ajouter Boite");
        boutonAjouterBoite.setPrefWidth(300);
        boutonAjouterBoite.setPrefHeight(60);
        boutonAjouterBoite.setStyle(styleNormal);

        boutonAjouterBoite.setOnMouseEntered(e -> boutonAjouterBoite.setStyle(styleSurvole));
        boutonAjouterBoite.setOnMouseExited(e -> boutonAjouterBoite.setStyle(styleNormal));
        boutonAjouterBoite.setOnAction(new ControleurBoutonModifierBoite(this, this.app.getMonCatalogue()));
        laPage.add(boutonAjouterBoite, 2, 4);

        //fin section

        Button boutonValider = new Button("Valider");
        boutonValider.setPrefWidth(300);
        boutonValider.setPrefHeight(60);
        boutonValider.setStyle(styleNormal);

        boutonValider.setOnMouseEntered(e -> boutonValider.setStyle(styleSurvole));
        boutonValider.setOnMouseExited(e -> boutonValider.setStyle(styleNormal));
        boutonValider.setOnAction(e -> this.modeCatalogue());
        laPage.add(boutonValider, 0, 5);

        return laPage;
    }


    public GridPane pageUtilisateurs(){
        String styleNormal = "-fx-font-weight: bold; -fx-background-color: #F47A13; -fx-text-fill: white;";
        String styleSurvole = "-fx-font-weight: bold; -fx-background-color: #ececec; -fx-text-fill: #F47A13;";
        GridPane laPage = new GridPane();
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(30));
        laPage.setVgap(20);
        laPage.setHgap(10);

        Text titre = new Text("Gérer les utilisateurs");
        titre.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(titre, 0, 1);

        this.tableUtilisateur = new TableView<>();
        this.tableUtilisateur.setPrefWidth(600);
        this.tableUtilisateur.setPrefHeight(300);
        
        TableColumn<Utilisateur, Integer> colonneId = new TableColumn<>("Id");
        colonneId.setCellValueFactory(new PropertyValueFactory<>("identifiant"));
        colonneId.setPrefWidth(300);
        TableColumn<Utilisateur, String> colonneRole = new TableColumn<>("Role");
        colonneRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colonneRole.setPrefWidth(300);
        String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
        String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";

        colonneId.setStyle(styleBlanc);
        colonneRole.setStyle(styleOrangePastel + " -fx-font-weight: bold;");

        this.tableUtilisateur.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }" 
        );
        this.tableUtilisateur.getStylesheets().add(
        "data:text/css," +
        ".table-row-cell:selected .table-cell { " +
        "    -fx-text-fill: #F47A13; " +
        "    -fx-font-weight: bold; " +
        "}" +
        ".table-view:focused .table-row-cell:focused { " +
        "    -fx-background-insets: 0; " +
        "    -fx-background-radius: 0; " +
        "}"
        );
        this.tableUtilisateur.getColumns().addAll(colonneId, colonneRole);
        this.tableUtilisateur.setPlaceholder(new Label("Aucune utilisateur.")); // cas impossible
        laPage.add(this.tableUtilisateur, 0, 2);

        Button btnSupprimer = new Button("Supprimer");
        btnSupprimer.setStyle("-fx-font-weight: bold; -fx-background-color: #D9534F; -fx-text-fill: white;");
        btnSupprimer.setOnAction(new ControleurBoutonSupprimerUtilisateur(this, this.app));
        laPage.add(btnSupprimer, 0, 3);

        Button boutonValider = new Button("Retour menu");
        boutonValider.setStyle(styleNormal);

        boutonValider.setOnMouseEntered(e -> boutonValider.setStyle(styleSurvole));
        boutonValider.setOnMouseExited(e -> boutonValider.setStyle(styleNormal));
        boutonValider.setOnAction(e -> this.modeMenu());
        laPage.add(boutonValider, 0, 4);

        return laPage;

    }

    public GridPane pageCatalogue() {
        String styleNormal = "-fx-font-weight: bold; -fx-background-color: #F47A13; -fx-text-fill: white;";
        String styleSurvole = "-fx-font-weight: bold; -fx-background-color: #ececec; -fx-text-fill: #F47A13;";

        GridPane laPage = new GridPane();
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(30));
        laPage.setVgap(20);
        laPage.setHgap(10);
        laPage.setStyle("-fx-font-size: 30px;");

        Text titre = new Text("Gérer le Catalogue");
        titre.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(titre, 0, 1, 2, 1);


        HBox zoneRecherche = new HBox(10);
        zoneRecherche.setAlignment(Pos.CENTER_LEFT);
        this.barreRechercheAdmin = new TextField();
        this.barreRechercheAdmin.setPromptText("Rechercher une boîte...");
        this.barreRechercheAdmin.setPrefWidth(400);
        Button btnFiltrer = new Button("Filtrer");
        btnFiltrer.setStyle(styleNormal);
        btnFiltrer.setOnMouseEntered(e -> btnFiltrer.setStyle(styleSurvole));
        btnFiltrer.setOnMouseExited(e -> btnFiltrer.setStyle(styleNormal));
        zoneRecherche.getChildren().addAll(this.barreRechercheAdmin, btnFiltrer);
        laPage.add(zoneRecherche, 0, 2);

        this.tableAdminCatalogue = new TableView<>();
        TableColumn<Boite, Integer> colonneId = new TableColumn<>("Id");
        colonneId.setCellValueFactory(new PropertyValueFactory<>("numBoite"));
        colonneId.setPrefWidth(70);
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
        TableColumn<Boite, Integer> colonneNbFigurine = new TableColumn<>("Figurines");
        colonneNbFigurine.setCellValueFactory(new PropertyValueFactory<>("nbFigurines"));
        colonneNbFigurine.setPrefWidth(50);
        TableColumn<Boite, Integer> colonneNbBoites = new TableColumn<>("Sous-Boites");
        colonneNbBoites.setCellValueFactory(new PropertyValueFactory<>("nbSousBoites"));
        colonneNbBoites.setPrefWidth(80);

        String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
        String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";
        colonneId.setStyle(styleBlanc);
        colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneTheme.setStyle(styleBlanc);
        colonneNbPiece.setStyle(styleOrangePastel);
        colonneAnnee.setStyle(styleBlanc);
        colonneNbFigurine.setStyle(styleOrangePastel);
        colonneNbBoites.setStyle(styleBlanc);

        this.tableAdminCatalogue.getStylesheets().add(
        "data:text/css," +
        ".table-row-cell:selected .table-cell { " +
        "    -fx-text-fill: #F47A13; " +
        "    -fx-font-weight: bold; " +
        "}" +
        ".table-view:focused .table-row-cell:focused { " +
        "    -fx-background-insets: 0; " +
        "    -fx-background-radius: 0; " +
        "}"
        );

        this.tableAdminCatalogue.getColumns().addAll(colonneId, colonneNom, colonneTheme, colonneNbPiece, colonneAnnee, colonneNbFigurine, colonneNbBoites);
        this.tableAdminCatalogue.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        this.tableAdminCatalogue.setPlaceholder(new Label("Le catalogue est vide, veuillez importer des boites."));
        this.tableAdminCatalogue.setPrefHeight(350);
        this.tableAdminCatalogue.setPrefWidth(1700);
        laPage.add(this.tableAdminCatalogue, 0, 3, 2, 1);

        HBox barrePagination = new HBox(20);
        barrePagination.setAlignment(Pos.CENTER);
        this.btnPrecedent = new Button("◀ Précédent");
        this.lblPage = new Label("Page 1 / 1");
        this.btnSuivant = new Button("Suivant ▶");
        
        this.btnPrecedent.setStyle("-fx-font-size: 18px;");
        this.btnSuivant.setStyle("-fx-font-size: 18px;");
        this.lblPage.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        this.btnPrecedent.setOnAction(e -> { if (pageCourante > 0) { pageCourante--; majTableau(); } });
        this.btnSuivant.setOnAction(e -> {
            int maxPage = (int) Math.ceil((double) listeComplete.size() / TAILLE_PAGE) - 1;
            if (pageCourante < maxPage) { pageCourante++; majTableau(); }
        });

        barrePagination.getChildren().addAll(this.btnPrecedent, this.lblPage, this.btnSuivant);
        laPage.add(barrePagination, 0, 4, 2, 1);

        HBox zoneActions = new HBox(20);
        zoneActions.setAlignment(Pos.CENTER_LEFT);
        
        Button btnModifier = new Button("Modifier");
        Button btnSupprimer = new Button("Supprimer");
        btnModifier.setStyle(styleNormal);
        btnModifier.setOnMouseEntered(e -> btnModifier.setStyle(styleSurvole));
        btnModifier.setOnMouseExited(e -> btnModifier.setStyle(styleNormal));
        btnSupprimer.setStyle("-fx-font-weight: bold; -fx-background-color: #D9534F; -fx-text-fill: white;");


        btnModifier.setOnAction(new ControleurBoutonModifierCatalogue(this, this.app.getMonCatalogue()));

        btnSupprimer.setOnAction(new ControleurBoutonSupprimerCatalogue(this, this.app.getMonCatalogue()));

        zoneActions.getChildren().addAll(btnModifier, btnSupprimer);
        laPage.add(zoneActions, 0, 5, 2, 1);


        Button boutonValider = new Button("Retour menu");
        boutonValider.setStyle(styleNormal);

        boutonValider.setOnMouseEntered(e -> boutonValider.setStyle(styleSurvole));
        boutonValider.setOnMouseExited(e -> boutonValider.setStyle(styleNormal));
        boutonValider.setOnAction(e -> this.modeMenu());
        laPage.add(boutonValider, 0, 6);

        return laPage;
    }

    public void majTableau() {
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

    public void afficherAlerte(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setTitle(titre); 
        a.setHeaderText(null); 
        a.setContentText(message); 
        a.showAndWait();
    }

    public Boite getBoiteSelectionneCatalogue(){
        return this.tableAdminCatalogue.getSelectionModel().getSelectedItem();
    }

    public Utilisateur getBoiteSelectionneUtilisateur(){
        return this.tableUtilisateur.getSelectionModel().getSelectedItem();
    }

    public ContenuPiece getContenuPiecesSelectionne(){
        return this.tablePiece.getSelectionModel().getSelectedItem();
    }

    public Figurine getFigurineSelectionne(){
        return this.tableFigurine.getSelectionModel().getSelectedItem();
    }

    public Boite getBoiteSelectionne(){
        return this.tableBoite.getSelectionModel().getSelectedItem();
    }

    public List<Boite> getListComplete(){
        return this.listeComplete;
    }

    public void setListComplete(List<Boite> liste){
        this.listeComplete = liste;
    }

    public void setTableCatalogue(ObservableList<Boite> collections){
        this.tableAdminCatalogue.setItems(collections);
    }

    public void setTablePiece(ObservableList<ContenuPiece> pieces){
        this.tablePiece.setItems(pieces);
    }

    public void setTableFigurine(ObservableList<Figurine> figurines){
        this.tableFigurine.setItems(figurines);
    }

    public void setTableBoite(ObservableList<Boite> boites){
        this.tableBoite.setItems(boites);
    }

    public void setPageCourante(int nb){
        this.pageCourante = nb;
    }

    public void setTableUtilisateur(ObservableList<Utilisateur> lesUtilisateurs){
        this.tableUtilisateur.setItems(lesUtilisateurs);
    }

    public void setBoiteSelectionnee(Boite boite){
        this.boiteSelectionnee = boite;
    }

    public Boite getBoiteSelectioneeModifier(){
        return this.boiteSelectionnee;
    }
}


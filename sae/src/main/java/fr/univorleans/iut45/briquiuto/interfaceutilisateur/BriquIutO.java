package fr.univorleans.iut45.briquiuto.interfaceutilisateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.control.ButtonBar.ButtonData ;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import javax.swing.ButtonGroup;

import fr.univorleans.iut45.briquiuto.Controleurs.*;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;
import fr.univorleans.iut45.briquiuto.metier.*;
import fr.univorleans.iut45.briquiuto.accesDonnees.TableauCollection;
import fr.univorleans.iut45.briquiuto.accesDonnees.Collection;

import java.util.Arrays;
import java.io.File;
import java.util.ArrayList;



public class BriquIutO extends Application {
    private Button boutonMenu;
    private Button boutonCollection;
    private Button boutonMaison;
    private Button boutonImporterTheme;
    private Button boutonImporterBrique;
    private Button boutonImporterNum;
    private Button boutonImporterPiece;
    private Button boutonImporter;
    private TextField tfIdentifiant;
    private TextField barreRecherche;
    private ComboBox<String> comboFiltres;
    private ComboBox<String> comboTri;
    private TableView<Boite> tableResultats;
    private ContextMenu menuDeroulant;
    private TableView<TableauCollection> tableCollection;
    private PasswordField pfMdp;
    private TextField tfParametre;
    private TextField tfParametre2;
    private Button boutonRecherche;
    private Button boutonCreerBoite;
    private Button boutonImporterBoite;
    private ConnexionAppli connexionAppli;
    private Stage stage = new Stage();
    private BorderPane root;
    private GridPane pageAccueil;
    private StackPane pageAuthentification;
    private Catalogue monCatalogue;
    private Collection collection;
    private Button logo;
    private PageAdmin pageAdmin;
    
    public static void main(String[] args) {
        launch(args);
    }

    public String getIdentifiant(){
        return this.tfIdentifiant.getText();
    }

    public String getMotDePasse(){
        return this.pfMdp.getText();
    }

    @Override
    public void init() {
        this.connexionAppli = new ConnexionAppli();
        this.monCatalogue = new Catalogue();
        this.collection = new Collection(monCatalogue, this.connexionAppli.getIdentifiant());
    }

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        
        this.root = new BorderPane();
        this.root.setStyle("-fx-background-color: white;");
        
        this.root.setTop(titre("Briqu’IUT’O", false, false));
        this.root.setCenter(pageConnection());
        this.desactiverLogo();
        
        Scene scene = new Scene(this.root);
        
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(650);
        primaryStage.setTitle("Briqu'IUT'O");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    private Scene laScene(Pane p){
        BorderPane fenetre = new BorderPane();
        HBox banniere = this.titre("Briqu’IUT’O", false, false);
        
        fenetre.setTop(banniere);
        //StackPane pageCo = pageConnection();
        //fenetre.setCenter(pageCo);
        //fenetre.setMargin(pageCo, new Insets(5));
        return new Scene(p, 700, 450);
        
    }  

    private HBox titre(String texte, boolean isBoutonMaison, boolean isBoutonCollection ) {
        HBox banniere = new HBox();
        banniere.setAlignment(Pos.CENTER_LEFT);
        banniere.setStyle(
        "-fx-background-color: #FCE2A6;" +
        "-fx-padding: 50px 30px 50px 30px;"
        );
        this.logo = new Button();
        logo.setStyle(
        "-fx-background-color: white;" +
        "-fx-background-radius: 50%;" +
        "-fx-min-width: 40px; -fx-max-width: 40px;" +
        "-fx-min-height: 40px; -fx-max-height: 40px;" +
        "-fx-padding: 0;"
        );
        ImageView imgLogo = new ImageView("file:img/logo.png");
        imgLogo.setFitHeight(55); 
        imgLogo.setPreserveRatio(true);
        logo.setGraphic(imgLogo);
        logo.setOnAction(new ControleurBoutonAccueil(this, this.connexionAppli));
        Label title = new Label(texte);
        title.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: black;");
        title.setTextAlignment(TextAlignment.CENTER);
        this.boutonMenu=new Button();
        ImageView imgMenu = new ImageView("file:img/boutonMenu.png");
        this.boutonMenu.setGraphic(imgMenu);
        this.boutonMenu.setStyle(
        "-fx-background-color: white;" +
        "-fx-background-radius: 50%;" +
        "-fx-min-width: 40px; -fx-max-width: 40px;" +
        "-fx-min-height: 40px; -fx-max-height: 40px;" +
        "-fx-padding: 0;"
        );
        Region espaceGauche = new Region();
        Region espaceDroite = new Region();
        Region espaceApres = new Region();
        espaceApres.setMinWidth(80);
        espaceApres.setPrefWidth(80);
        HBox.setHgrow(espaceGauche, Priority.ALWAYS);
        HBox.setHgrow(espaceDroite, Priority.ALWAYS);
        if (isBoutonCollection){
            this.boutonCollection=new Button();
            ImageView imgCollection = new ImageView("file:img/logoCollection.png");
            imgCollection.setFitHeight(100);
            imgCollection.setFitWidth(100);
            this.boutonCollection.setGraphic(imgCollection);
            this.boutonCollection.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 50%;" +
            "-fx-min-width: 40px; -fx-max-width: 40px;" +
            "-fx-min-height: 40px; -fx-max-height: 40px;" +
            "-fx-padding: 0;"
            );
            this.boutonCollection.setOnAction(new ControleurBoutonCollection(this, this.collection));
            banniere.getChildren().addAll(logo, espaceGauche, title, espaceDroite, this.boutonCollection, espaceApres, this.boutonMenu);
        }
        else if (isBoutonMaison){
            this.boutonMaison=new Button();
            ImageView imgMaison = new ImageView("file:img/logoMaison.png");
            imgMaison.setFitHeight(100);
            imgMaison.setFitWidth(100);
            this.boutonMaison.setGraphic(imgMaison);
            this.boutonMaison.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 50%;" +
            "-fx-min-width: 40px; -fx-max-width: 40px;" +
            "-fx-min-height: 40px; -fx-max-height: 40px;" +
            "-fx-padding: 0;"
            );
            this.boutonMaison.setOnAction(new ControleurBoutonAccueil(this, this.connexionAppli));
            banniere.getChildren().addAll(logo, espaceGauche, title, espaceDroite, this.boutonMaison, espaceApres, this.boutonMenu);
        }
        else{
            banniere.getChildren().addAll(logo, espaceGauche, title, espaceDroite, espaceApres, this.boutonMenu);
        }
        this.boutonMenu.setOnAction(new ControleurBoutonMenu(this));
        return banniere;
    }

    public void desactiverLogo(){
    if (this.logo != null) {
        this.logo.setMouseTransparent(true);  // Bloque tous les clics et effets de survol
        this.logo.setFocusTraversable(false); // Évite qu'on puisse le sélectionner avec la touche Tab
        }
    }

public void activerLogo(){
    if (this.logo != null) {
        this.logo.setMouseTransparent(false); // Rend à nouveau le bouton cliquable
        this.logo.setFocusTraversable(true);
        }
    }

    

    private StackPane pageConnection(){ //**Saisir des préventions d'alertes+Bouton griser tant que tf pas remplis */
        StackPane p = new StackPane();
        this.desactiverLogo();
        VBox authentification = new VBox(20);
        Text bienvenue = new Text("Bienvenue, veuillez vous\nauthentifier ");
        bienvenue.setStyle("-fx-font-family: 'Open Sans'; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: black;");
        bienvenue.setTextAlignment(TextAlignment.CENTER);
        this.tfIdentifiant = new TextField();
        this.tfIdentifiant.setPromptText("Identifiant");
        this.pfMdp = new PasswordField();
        this.pfMdp.setPromptText("Mot de passe");
        HBox rep = new HBox(16);
        Button boutonConnecter = new Button("Se connecter");
        Button inscrire = new Button("S'inscrire");
        boutonConnecter.setStyle(
        "-fx-padding: 0;"+
        "-fx-text-fill: #000000;" +
        "-fx-border-color: #000000;"+
        "-fx-border-radius: 25px;"+
        "-fx-background-radius: 25px; "
        );
        inscrire.setStyle(
        "-fx-border-color: #000000;"+
        "-fx-border-radius: 25px;"+
        "-fx-background-radius: 25px; "+
        "-fx-padding: 0;"
        );
        boutonConnecter.setOnAction(new ControleurConnexion(this.connexionAppli, this, this.collection));
        inscrire.setOnAction(new ControleurInscription(this.connexionAppli, this));
        rep.getChildren().add(inscrire);
        rep.getChildren().add(boutonConnecter);
        authentification.getChildren().add(bienvenue);
        authentification.getChildren().add(this.tfIdentifiant);
        authentification.getChildren().add(this.pfMdp);
        authentification.getChildren().add(rep);
        
        authentification.setStyle(
        "-fx-background-color: #FFFFFF;" +
        "-fx-border-color: #F47A13;" +
        "-fx-border-width: 4px;"+
        "-fx-border-radius: 20px;" +
        "-fx-background-radius: 20px;" +
        "-fx-padding: 30px;"
        );
        authentification.setAlignment(Pos.CENTER);
        rep.setAlignment(Pos.CENTER);
        boutonConnecter.disableProperty().bind(this.tfIdentifiant.textProperty().isEmpty().or(this.pfMdp.textProperty().isEmpty()));
        inscrire.disableProperty().bind(this.tfIdentifiant.textProperty().isEmpty().or(this.pfMdp.textProperty().isEmpty()));
        p.setMargin(authentification, new Insets(100));
        bienvenue.maxHeight(500);
        this.pfMdp.setMaxWidth(250);
        this.tfIdentifiant.setMaxWidth(250);
        this.tfIdentifiant.setPrefWidth(250);
        this.pfMdp.setPrefWidth(250);
        boutonConnecter.setPrefWidth(117);
        inscrire.setPrefWidth(117);
        boutonConnecter.setMaxWidth(250);
        inscrire.setMaxWidth(250);
        authentification.setPrefWidth(200);
        authentification.setMaxWidth(200);
        authentification.setPrefHeight(200);
        authentification.setMaxHeight(200);
        p.getChildren().add(authentification);
        p.setAlignment(authentification, Pos.CENTER);
        
        return p;
    }

    private GridPane pageAccueil(){
        int tailleBoutonImage = 400;
        int taillePoliceBouton = tailleBoutonImage/8;
        int espacementLettresOmbres = taillePoliceBouton/8;
        int paddingBoutons = tailleBoutonImage/2;

        String styleNormal = 
        "-fx-background-color: transparent; " +
        "-fx-border-color: black; " +
        "-fx-border-width: 5px; " +
        "-fx-border-radius: 5px; " +
        "-fx-background-radius: 5px; " +
        "-fx-padding: 0;";

        String styleSurvole = 
        "-fx-background-color: #f0f0f0; " +
        "-fx-border-color: #ff8c00; " +
        "-fx-border-width: 5px; " +
        "-fx-border-radius: 5px; " +
        "-fx-background-radius: 5px; " +
        "-fx-padding: 0;";

        GridPane gridPane = new GridPane();
        VBox accueil = new VBox();
        Text fonctionnalite = new Text("Fonctionnalités");
        fonctionnalite.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        accueil.getChildren().add(fonctionnalite);
        HBox choix = new HBox();


        // les boutons
        this.boutonRecherche = new Button();
        ImageView imgRecherche = new ImageView("file:img/logoRecherche.jpeg");
        imgRecherche.setFitHeight(tailleBoutonImage);
        imgRecherche.setFitWidth(tailleBoutonImage);
        Text texteRecherche = new Text("Recherche");
        texteRecherche.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        Text texteRecherche2 = new Text("Recherche");
        texteRecherche2.setStyle("-fx-fill: white; -fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(texteRecherche, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane.setMargin(texteRecherche2, new javafx.geometry.Insets(tailleBoutonImage/1.7 - espacementLettresOmbres, 0, 0, espacementLettresOmbres));
        StackPane conteneurBoutonRecherche = new StackPane(imgRecherche, texteRecherche, texteRecherche2);
        conteneurBoutonRecherche.setAlignment(Pos.CENTER);
        conteneurBoutonRecherche.setPickOnBounds(true);
        this.boutonRecherche.setGraphic(conteneurBoutonRecherche);
        this.boutonRecherche.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonRecherche.setStyle(styleNormal);
        this.boutonRecherche.setOnMouseEntered(e -> conteneurBoutonRecherche.setStyle(styleSurvole));
        this.boutonRecherche.setOnMouseExited(e -> conteneurBoutonRecherche.setStyle(styleNormal));
        this.boutonRecherche.setOnAction(new ControleurBoutonPageRecherche(this));

        this.boutonCreerBoite = new Button();
        ImageView imgCreerBoite = new ImageView("file:img/logoCreerUneBoite.png");
        imgCreerBoite.setFitHeight(tailleBoutonImage);
        imgCreerBoite.setFitWidth(tailleBoutonImage/4*5);
        Text texteCreerBoite = new Text("Créer une boite");
        texteCreerBoite.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        Text texteCreerBoite2 = new Text("Créer une boite");
        texteCreerBoite2.setStyle("-fx-fill: white; -fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(texteCreerBoite, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane.setMargin(texteCreerBoite2, new javafx.geometry.Insets(tailleBoutonImage/1.7 - espacementLettresOmbres, 0, 0, espacementLettresOmbres));
        StackPane conteneurBoutonCreerBoite = new StackPane(imgCreerBoite, texteCreerBoite, texteCreerBoite2);
        conteneurBoutonCreerBoite.setAlignment(Pos.CENTER);
        this.boutonCreerBoite.setGraphic(conteneurBoutonCreerBoite);
        this.boutonCreerBoite.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonCreerBoite.setStyle(styleNormal);
        this.boutonCreerBoite.setOnMouseEntered(e -> conteneurBoutonCreerBoite.setStyle(styleSurvole));
        this.boutonCreerBoite.setOnMouseExited(e -> conteneurBoutonCreerBoite.setStyle(styleNormal));
        this.boutonCreerBoite.setOnAction(new ControleurBoutonCreation(this));


        this.boutonImporterBoite = new Button();
        ImageView imgImporteBoite = new ImageView("file:img/logoImporterUneBoite.png");
        imgImporteBoite.setFitHeight(tailleBoutonImage);
        imgImporteBoite.setFitWidth(tailleBoutonImage);
        Text texteImporter = new Text("Importer des\nboites");
        texteImporter.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        texteImporter.setTextAlignment(TextAlignment.CENTER);
        Text texteImporter2 = new Text("Importer des\nboites");
        texteImporter2.setStyle("-fx-fill: white; -fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        texteImporter2.setTextAlignment(TextAlignment.CENTER);
        StackPane.setMargin(texteImporter, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane.setMargin(texteImporter2, new javafx.geometry.Insets(tailleBoutonImage/1.7 - espacementLettresOmbres, 0, 0, espacementLettresOmbres));
        StackPane conteneurBoutonImporterBoite = new StackPane(imgImporteBoite, texteImporter, texteImporter2);
        conteneurBoutonImporterBoite.setAlignment(Pos.CENTER);
        this.boutonImporterBoite.setGraphic(conteneurBoutonImporterBoite);
        this.boutonImporterBoite.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonImporterBoite.setStyle(styleNormal);
        this.boutonImporterBoite.setOnMouseEntered(e -> conteneurBoutonImporterBoite.setStyle(styleSurvole));
        this.boutonImporterBoite.setOnMouseExited(e -> conteneurBoutonImporterBoite.setStyle(styleNormal));
        this.boutonImporterBoite.setOnAction(new ControleurBoutonImporterBoite(this));


        choix.getChildren().addAll(this.boutonRecherche, this.boutonCreerBoite, this.boutonImporterBoite);
        choix.setAlignment(Pos.CENTER);
        choix.setSpacing(paddingBoutons);
        accueil.getChildren().add(choix);
        

        gridPane.getChildren().add(accueil);
        gridPane.setAlignment(Pos.CENTER);
        return gridPane;
    }

    private GridPane pageRecherche() {
        String styleNormal =
        "-fx-font-weight: bold; " +
        "-fx-background-color: #F47A13; " +
        "-fx-text-fill: white; ";
        String styleSurvole = 
        "-fx-font-weight: bold; " +
        "-fx-background-color: #ececec; " +
        "-fx-text-fill: #F47A13; ";

        GridPane laPage = new GridPane();
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(30));
        laPage.setVgap(20);
        laPage.setHgap(10);
        Text rechercheTitre = new Text("Recherche de Boîtes / Pièces");
        rechercheTitre.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 24px; -fx-font-weight: bold;");
        laPage.add(rechercheTitre, 0, 0, 2, 1); // Occupe 2 colonnes

        HBox zoneRecherche = new HBox(10);
        zoneRecherche.setAlignment(Pos.CENTER_LEFT);
        
        this.barreRecherche = new TextField();
        this.barreRecherche.setPromptText("Entrez votre recherche...");
        this.barreRecherche.setPrefWidth(400);
        
        Button boutonValiderRecherche = new Button("Rechercher");
        boutonValiderRecherche.setStyle(styleNormal);
        boutonValiderRecherche.setOnAction(new ControleurRecherche(this.monCatalogue, this));
        boutonValiderRecherche.setOnMouseEntered(e -> boutonValiderRecherche.setStyle(styleSurvole));
        boutonValiderRecherche.setOnMouseExited(e -> boutonValiderRecherche.setStyle(styleNormal));
        
        zoneRecherche.getChildren().addAll(this.barreRecherche, boutonValiderRecherche);
        laPage.add(zoneRecherche, 0, 1);

        HBox zoneFiltres = new HBox(15);
        zoneFiltres.setAlignment(Pos.CENTER_LEFT);
        
        Label filtrerPar = new Label("Filtrer par :");
        filtrerPar.setStyle("-fx-font-weight: bold;");
        
        this.comboFiltres = new ComboBox<>();
        this.comboFiltres.getItems().addAll("Tous", "Par Thème", "Par Brique", "Par Identifiant", "Par Nom", "Par Nombre De Pièces", "Par Année");
        this.comboFiltres.setValue("Tous");

        Label trierPar = new Label("Trier par :");
        trierPar.setStyle("-fx-font-weight: bold;");

        this.comboTri = new ComboBox<>();
        this.comboTri.getItems().addAll("Par Nom", "Par Thème", "Par Nombre De Pièces", "Par Année");
        this.comboTri.setValue("Par Nom");
        
        zoneFiltres.getChildren().addAll(filtrerPar, this.comboFiltres, trierPar, this.comboTri);
        laPage.add(zoneFiltres, 0, 2);

        this.tableResultats = new TableView<>();
        this.tableResultats.setPrefWidth(600);
        this.tableResultats.setPrefHeight(300);
        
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

        colonneId.setStyle(styleBlanc);
        colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneTheme.setStyle(styleBlanc);
        colonneNbPiece.setStyle(styleOrangePastel);
        colonneAnnee.setStyle(styleBlanc);

        this.tableResultats.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }" 
        );

        this.tableResultats.getStylesheets().add(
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
        
        this.tableResultats.getColumns().addAll(colonneId, colonneNom, colonneTheme,colonneNbPiece,colonneAnnee);
        this.tableResultats.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        this.tableResultats.setPlaceholder(new Label("Aucun résultat ne correspond à votre recherche."));
        this.tableResultats.setPrefHeight(450);
        this.tableResultats.setPrefWidth(1500);
        
        laPage.add(this.tableResultats, 0, 3);

        
        Button boutonAjouterCollection = new Button("Ajouter à ma collection");
        boutonAjouterCollection.setStyle(styleNormal);
        boutonAjouterCollection.setOnAction(new ControleurBoutonAjouterCollection(this, this.collection));
        boutonAjouterCollection.setOnMouseEntered(e -> boutonAjouterCollection.setStyle(styleSurvole));
        boutonAjouterCollection.setOnMouseExited(e -> boutonAjouterCollection.setStyle(styleNormal));

        laPage.add(boutonAjouterCollection, 0, 4);
        laPage.setStyle("-fx-font-size: 30px;");

        return laPage;
    }

    private GridPane pageCreation(){
        String styleNormal =
        "-fx-font-weight: bold; " +
        "-fx-background-color: #F47A13; " +
        "-fx-text-fill: white; ";
        String styleSurvole = 
        "-fx-font-weight: bold; " +
        "-fx-background-color: #ececec; " +
        "-fx-text-fill: #F47A13;";
        GridPane laPage = new GridPane();
        VBox vBoxPrincipale = new VBox();

        TextField nomb = new TextField();
        nomb.setPromptText("Nom de la boîte");
        nomb.setPrefWidth(600);

        HBox mainHBox = new HBox();

        TitledPane vba = new TitledPane();
        vba.setText("Liste pièces");
        TextArea taMaJ = new TextArea();
        taMaJ.setEditable(false);
        taMaJ.setPrefSize(450, 250);
        vba.setCollapsible(false);
        vba.setContent(taMaJ);

        VBox vbb = new VBox();

        HBox hba = new HBox();

        TextField nomp = new TextField();
        nomp.setPromptText("Nom pièce ou Numéro (ex: 3622)");
        nomp.setPrefWidth(220);

        TextField idCoulField = new TextField();
        idCoulField.setPromptText("Nom couleur (ex: Red)");
        idCoulField.setPrefWidth(160);

        Spinner<Integer> quantiteSpinner = new Spinner<>(1, 100, 1);
        quantiteSpinner.setPrefWidth(70);

        hba.getChildren().addAll(nomp, idCoulField, quantiteSpinner);
        hba.setSpacing(10);

        HBox hbb = new HBox();
        Button bout1 = new Button("Ajouter");

        ControleurBoutonAjouterPiece monControleur = new ControleurBoutonAjouterPiece(
            nomp, 
            idCoulField, 
            quantiteSpinner, 
            taMaJ,
            this.monCatalogue
        );
        bout1.setOnAction(monControleur);
        bout1.setStyle(styleNormal);
        bout1.setOnMouseEntered(e -> bout1.setStyle(styleSurvole));
        bout1.setOnMouseExited(e -> bout1.setStyle(styleNormal));
        nomp.setOnAction(monControleur);
        idCoulField.setOnAction(monControleur);

        Button bout2 = new Button("Supprimer");
        ControleurBoutonRetirerPiece monControleurSupprimer = new ControleurBoutonRetirerPiece(
            nomp, 
            idCoulField,
            quantiteSpinner, 
            taMaJ,
            this.monCatalogue
        );

        bout2.setStyle(styleNormal);
        bout2.setOnMouseEntered(e -> bout2.setStyle(styleSurvole));
        bout2.setOnMouseExited(e -> bout2.setStyle(styleNormal));
        bout2.setOnAction(monControleurSupprimer);

        hbb.getChildren().addAll(bout1, bout2);
        hbb.setSpacing(10);

        vbb.getChildren().addAll(hba, hbb);
        vbb.setSpacing(10);
        vbb.setPadding(new Insets(10));

        mainHBox.getChildren().addAll(vba, vbb);
        mainHBox.setSpacing(10);
        mainHBox.setPadding(new Insets(10));

        Button bout3 = new Button("Terminer");
        bout3.setAlignment(Pos.CENTER);
        ControleurBoutonTerminerBoite monControleurTerminer = new ControleurBoutonTerminerBoite(monCatalogue, taMaJ, nomb);
        bout3.setOnAction(monControleurTerminer);

        bout3.setStyle(styleNormal);
        bout3.setOnMouseEntered(e -> bout3.setStyle(styleSurvole));
        bout3.setOnMouseExited(e -> bout3.setStyle(styleNormal));

        
        vBoxPrincipale.getChildren().addAll(nomb, mainHBox, bout3);
        vBoxPrincipale.setSpacing(15);
        vBoxPrincipale.setPadding(new Insets(15));
        vBoxPrincipale.setAlignment(Pos.CENTER);

        laPage.getChildren().add(vBoxPrincipale);
        laPage.setAlignment(Pos.TOP_CENTER);
        laPage.setPadding(new Insets(15));
        
        vBoxPrincipale.setStyle("-fx-background-color: #ffffff; -fx-border-color: #ff8c00; -fx-border-width: 5px; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        return laPage;
    }

    public TilePane pageImporter(){
        TilePane page = new TilePane();
        page.setPrefColumns(2);
        page.setPrefRows(2);
        page.setHgap(40);
        page.setVgap(40);
        page.setAlignment(Pos.CENTER);
        page.setTileAlignment(Pos.CENTER);
        int tailleBoutonImage = 300;
        int taillePoliceBouton = tailleBoutonImage/8;
        int espacementLettresOmbres = taillePoliceBouton/8;
        int paddingBoutons = tailleBoutonImage/2;

        int largeurCarre = (tailleBoutonImage * 2) + 40 + 300;
        page.setMaxWidth(largeurCarre);

        String styleNormal = 
        "-fx-background-color: transparent; " +
        "-fx-border-color: black; " +
        "-fx-border-width: 5px; " +
        "-fx-border-radius: 5px; " +
        "-fx-background-radius: 5px; " +
        "-fx-padding: 0;";

        String styleSurvole = 
        "-fx-background-color: #f0f0f0; " +
        "-fx-border-color: #ff8c00; " +
        "-fx-border-width: 5px; " +
        "-fx-border-radius: 5px; " +
        "-fx-background-radius: 5px; " +
        "-fx-padding: 0;";

        // bouton theme
        this.boutonImporterTheme = new Button();
        ImageView imgTheme = new ImageView("file:img/logoTheme.png");
        imgTheme.setFitHeight(tailleBoutonImage);
        imgTheme.setFitWidth(tailleBoutonImage);
        Text texteRecherche = new Text("Par thème");
        texteRecherche.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(texteRecherche, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane conteneurBoutonImporterTheme = new StackPane(imgTheme, texteRecherche);
        conteneurBoutonImporterTheme.setAlignment(Pos.CENTER);
        conteneurBoutonImporterTheme.setPickOnBounds(true);
        this.boutonImporterTheme.setGraphic(conteneurBoutonImporterTheme);
        this.boutonImporterTheme.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonImporterTheme.setStyle(styleNormal);
        this.boutonImporterTheme.setOnMouseEntered(e -> conteneurBoutonImporterTheme.setStyle(styleSurvole));
        this.boutonImporterTheme.setOnMouseExited(e -> conteneurBoutonImporterTheme.setStyle(styleNormal));
        this.boutonImporterTheme.setOnAction(new ControleurBoutonImporter(this));

        // bouton brique
        this.boutonImporterBrique = new Button();
        ImageView imgBrique = new ImageView("file:img/logoBrique.png");
        imgBrique.setFitHeight(tailleBoutonImage);
        imgBrique.setFitWidth(tailleBoutonImage);
        Text texteBrique = new Text("Par brique");
        texteBrique.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(texteBrique, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane conteneurBoutonImporterBrique = new StackPane(imgBrique, texteBrique);
        conteneurBoutonImporterBrique.setAlignment(Pos.CENTER);
        conteneurBoutonImporterBrique.setPickOnBounds(true);
        this.boutonImporterBrique.setGraphic(conteneurBoutonImporterBrique);
        this.boutonImporterBrique.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonImporterBrique.setStyle(styleNormal);
        this.boutonImporterBrique.setOnMouseEntered(e -> conteneurBoutonImporterBrique.setStyle(styleSurvole));
        this.boutonImporterBrique.setOnMouseExited(e -> conteneurBoutonImporterBrique.setStyle(styleNormal));
        this.boutonImporterBrique.setOnAction(new ControleurBoutonImporter(this));

        // bouton num
        this.boutonImporterNum = new Button();
        ImageView imgNum = new ImageView("file:img/logoId.png");
        imgNum.setFitHeight(tailleBoutonImage);
        imgNum.setFitWidth(tailleBoutonImage);
        Text texteNum = new Text("Par num");
        texteNum.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(texteNum, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane conteneurBoutonImporterNum = new StackPane(imgNum, texteNum);
        conteneurBoutonImporterNum.setAlignment(Pos.CENTER);
        conteneurBoutonImporterNum.setPickOnBounds(true);
        this.boutonImporterNum.setGraphic(conteneurBoutonImporterNum);
        this.boutonImporterNum.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonImporterNum.setStyle(styleNormal);
        this.boutonImporterNum.setOnMouseEntered(e -> conteneurBoutonImporterNum.setStyle(styleSurvole));
        this.boutonImporterNum.setOnMouseExited(e -> conteneurBoutonImporterNum.setStyle(styleNormal));
        this.boutonImporterNum.setOnAction(new ControleurBoutonImporter(this));

        // bouton piece
        this.boutonImporterPiece = new Button();
        ImageView imgPiece = new ImageView("file:img/logoPiece.png");
        imgPiece.setFitHeight(tailleBoutonImage);
        imgPiece.setFitWidth(tailleBoutonImage);
        Text textePiece = new Text("Par pièce");
        textePiece.setStyle("-fx-font-size: " + taillePoliceBouton + "px; -fx-font-weight: bold;");
        StackPane.setMargin(textePiece, new javafx.geometry.Insets(tailleBoutonImage/1.7, 0, 0, 0));
        StackPane conteneurBoutonImporterPiece = new StackPane(imgPiece, textePiece);
        conteneurBoutonImporterPiece.setAlignment(Pos.CENTER);
        conteneurBoutonImporterPiece.setPickOnBounds(true);
        this.boutonImporterPiece.setGraphic(conteneurBoutonImporterPiece);
        this.boutonImporterPiece.setStyle("-fx-background-color: transparent; ");
        conteneurBoutonImporterPiece.setStyle(styleNormal);
        this.boutonImporterPiece.setOnMouseEntered(e -> conteneurBoutonImporterPiece.setStyle(styleSurvole));
        this.boutonImporterPiece.setOnMouseExited(e -> conteneurBoutonImporterPiece.setStyle(styleNormal));
        this.boutonImporterPiece.setOnAction(new ControleurBoutonImporter(this));

        page.getChildren().addAll(this.boutonImporterTheme, this.boutonImporterBrique, this.boutonImporterNum, this.boutonImporterPiece);
        return page;

    }

    public GridPane pageImporterPar(String critere){
        String styleNormal = "-fx-font-size: 20px; " +
        "-fx-font-weight: bold; " +
        "-fx-background-color: #F47A13; " +
        "-fx-text-fill: white; " +
        "-fx-background-radius: 25px; " +
        "-fx-border-radius: 25px;";
        String styleSurvole = 
        "-fx-font-size: 20px; " +
        "-fx-font-weight: bold; " +
        "-fx-background-color: #ececec; " +
        "-fx-text-fill: #F47A13; " +
        "-fx-background-radius: 25px; " +
        "-fx-border-radius: 25px;";
        String styleTf = 
        "-fx-font-size: 20px; " +
        "-fx-alignment: center; " +
        "-fx-background-radius: 25px; " +
        "-fx-border-radius: 25px; " +
        "-fx-border-color: #cccccc; " + 
        "-fx-border-width: 1px;";

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        VBox accueil = new VBox(100);
        accueil.setAlignment(Pos.CENTER);
        accueil.setPadding(new Insets(40));
        Text parCritere = new Text("Par " + critere);
        parCritere.setStyle("-fx-font-size: 50px; -fx-font-weight: bold;");
        
        String promptText = "";

        this.tfParametre2 = null;
        switch (critere) {
            case "thème":
                promptText = "Choisir un nom de thème";
                break;

            case "brique":
                promptText = "Choisir un nom de pièce";
                break;

            case "num":
                promptText = "Choisir un numéro de boite";
                break;

            case "pièce":
                promptText = "Choisir un nom de pièce ";
                this.tfParametre2 = new TextField();
                this.tfParametre2.setPromptText("Choisir un nom de couleur");
                this.tfParametre2.setStyle(styleTf);
                this.tfParametre2.setPrefWidth(500);
                this.tfParametre2.setMaxWidth(500);
                this.tfParametre2.setPrefHeight(60);
                this.tfParametre2.setMaxHeight(60);
                


            default:
                break;
        }

        this.tfParametre = new TextField();
        this.tfParametre.setPromptText(promptText);
        this.tfParametre.setStyle(styleTf);
        this.tfParametre.setPrefWidth(500);
        this.tfParametre.setMaxWidth(500);
        this.tfParametre.setPrefHeight(60);
        this.tfParametre.setMaxHeight(60);
        this.boutonImporter = new Button("Importer");
        this.boutonImporter.setPrefWidth(300);
        this.boutonImporter.setMaxWidth(300);
        this.boutonImporter.setPrefHeight(60);
        this.boutonImporter.setMaxHeight(60);
        this.boutonImporter.setStyle(styleNormal);

        this.boutonImporter.setOnMouseEntered(e -> this.boutonImporter.setStyle(styleSurvole));
        this.boutonImporter.setOnMouseExited(e -> this.boutonImporter.setStyle(styleNormal));
        this.boutonImporter.setOnAction(new ControleurImporter(this.monCatalogue, this));
        if (this.tfParametre2 != null){
            accueil.getChildren().addAll(parCritere, this.tfParametre, this.tfParametre2, this.boutonImporter);
        }
        else{
            accueil.getChildren().addAll(parCritere, this.tfParametre, this.boutonImporter);
        }
        gridPane.getChildren().add(accueil);
        return gridPane;
    }

    public GridPane pageCollection(){
        
        String styleNormal = "-fx-font-size: 20px; " +
        "-fx-font-weight: bold; " +
        "-fx-background-color: #D9534F; " +
        "-fx-text-fill: white; " +
        "-fx-background-radius: 25px; " +
        "-fx-border-radius: 25px;";
        String styleSurvole = 
        "-fx-font-size: 20px; " +
        "-fx-font-weight: bold; " +
        "-fx-background-color: #ececec; " +
        "-fx-text-fill: #D9534F; " +
        "-fx-background-radius: 25px; " +
        "-fx-border-radius: 25px;";

        GridPane gridPane = new GridPane();
        this.tableCollection = new TableView<>();
        this.tableCollection.setPrefWidth(600);
        this.tableCollection.setPrefHeight(300);
        
        TableColumn<TableauCollection, String> colonneNom = new TableColumn<>("Nom");
        colonneNom.setCellValueFactory(new PropertyValueFactory<>("nomBoite"));
        colonneNom.setPrefWidth(150);
        TableColumn<TableauCollection, String> colonneTheme = new TableColumn<>("Thème");
        colonneTheme.setCellValueFactory(new PropertyValueFactory<>("nomTheme"));
        colonneTheme.setPrefWidth(150);
        TableColumn<TableauCollection, String> colonneNbPiece = new TableColumn<>("Pièces");
        colonneNbPiece.setCellValueFactory(new PropertyValueFactory<>("nombrePieces"));
        colonneNbPiece.setPrefWidth(150);
        TableColumn<TableauCollection, String> colonneAnnee = new TableColumn<>("Année");
        colonneAnnee.setCellValueFactory(new PropertyValueFactory<>("strAnnee"));
        colonneAnnee.setPrefWidth(150);
        TableColumn<TableauCollection, String> colonnePossedee = new TableColumn<>("Possedée");
        colonnePossedee.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        colonnePossedee.setPrefWidth(150);
        String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
        String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";

        colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;");
        colonneTheme.setStyle(styleBlanc);
        colonneNbPiece.setStyle(styleOrangePastel);
        colonneAnnee.setStyle(styleBlanc);
        colonnePossedee.setStyle(styleOrangePastel);

        this.tableCollection.setStyle(
        ".column-header { -fx-background-color: #F47A13; }" +
        ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }" +
        ".column-header-background { -fx-border-color: #000000; -fx-border-width: 0 0 2px 0; }"
        );

        this.tableCollection.getStylesheets().add(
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
        
        this.tableCollection.getColumns().addAll(colonneNom, colonneTheme, colonneNbPiece, colonneAnnee, colonnePossedee);
        this.tableCollection.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        this.tableCollection.setPlaceholder(new Label("Ma collection est vide."));
        this.tableCollection.setPrefHeight(450);
        this.tableCollection.setPrefWidth(1500);

        Button boutonSupprimer = new Button("Supprimer une boite de ma collection");
        boutonSupprimer.setStyle(styleNormal);
        boutonSupprimer.setOnMouseEntered(e -> boutonSupprimer.setStyle(styleSurvole));
        boutonSupprimer.setOnMouseExited(e -> boutonSupprimer.setStyle(styleNormal));
        boutonSupprimer.setOnAction(new ControleurBoutonSupprimerCollection(this, this.collection));

        

        gridPane.add(this.tableCollection, 0, 1);
        gridPane.add(boutonSupprimer, 0, 2);
        gridPane.setStyle("-fx-font-size: 30px;");
        gridPane.setAlignment(javafx.geometry.Pos.CENTER);
        GridPane.setHalignment(boutonSupprimer, javafx.geometry.HPos.CENTER);
        GridPane.setMargin(boutonSupprimer, new javafx.geometry.Insets(30, 0, 0, 0));
        gridPane.setPadding(new javafx.geometry.Insets(30));
        return gridPane;

    }


    public void modeProfil(){
        ContextMenu menuProfil = new ContextMenu();
        int taille = 40;
        menuProfil.setStyle("-fx-background-color: white; "+ 
        "-fx-font-size: "+ taille +"px; " +
        "-fx-background-radius: 15px; " +
        "-fx-border-color: #F47A13; "+
        "-fx-border-radius: 15px; "+
        "-fx-border-width: 2px; "+
        "-fx-padding: 10px;");
        Label labelIdentifiant = new Label("Identifiant: " + this.connexionAppli.getIdentifiant());
        labelIdentifiant.setStyle("-fx-font-weight: bold; -fx-text-fill: black; -fx-padding: 5px 20px; -fx-background-color: white;");
        labelIdentifiant.setFocusTraversable(false);

        CustomMenuItem textIdentifiant = new CustomMenuItem(labelIdentifiant);
        textIdentifiant.setHideOnClick(false);
        textIdentifiant.setStyle(
        "-fx-background-color: white; " +
        "-fx-border-width: 0; " +
        "-fx-border-color: transparent; " +
        "-fx-background-insets: 0; " +
        "-fx-focus-color: transparent; " +
        "-fx-faint-focus-color: transparent; " +
        "-fx-background-radius: 0; " +
        "-fx-padding: 0;"
    );
        menuProfil.getItems().add(textIdentifiant);
        menuProfil.show(this.boutonMenu, javafx.geometry.Side.BOTTOM, 5, 5);

    }

    public void modeMenu(){
        this.menuDeroulant = new ContextMenu();
        int taille = 40;
        this.menuDeroulant.setStyle("-fx-background-color: white; "+ 
        "-fx-font-size: "+ taille +"px; " +
        "-fx-background-radius: 15px; " +
        "-fx-border-color: #F47A13; "+
        "-fx-border-radius: 15px; "+
        "-fx-border-width: 2px; "+
        "-fx-padding: 10px;");
        

        MenuItem boutonProfil = new MenuItem("Profil");
        boutonProfil.setOnAction(new ControleurModeProfil(this));
        ImageView profil;
        if (this.connexionAppli.getRole().equals("admin")){
            profil = new ImageView(new Image("file:img/imageYuki.jpeg"));
        }
        else{
            profil = new ImageView(new Image("file:img/logoUtilisateur.png"));
        }
        profil.setFitHeight(taille);
        profil.setFitWidth(taille);
        boutonProfil.setGraphic(profil);
        MenuItem boutonParametres = new MenuItem("Paramètres");
        ImageView parametre = new ImageView(new Image("file:img/logoParametres.png"));
        parametre.setFitHeight(taille);
        parametre.setFitWidth(taille);
        boutonParametres.setGraphic(parametre);
        MenuItem boutonAPropos = new MenuItem("A propos");
        ImageView information = new ImageView(new Image("file:img/logoInformation.png"));
        information.setFitHeight(taille);
        information.setFitWidth(taille);
        boutonAPropos.setGraphic(information);
        MenuItem boutonDeconnexion = new MenuItem("Se déconnecter");
        boutonDeconnexion.setOnAction(new ControleurDeconnexion(this.connexionAppli, this, this.collection));
        boutonDeconnexion.setStyle("-fx-text-fill: red;");
        if (this.connexionAppli.getRole()==null){
            this.menuDeroulant.getItems().addAll(boutonProfil, boutonParametres, boutonAPropos, new SeparatorMenuItem(), boutonDeconnexion);
        }
        else if (this.connexionAppli.getRole().equals("admin")){
            MenuItem boutonModeAdmin = new MenuItem("Mode admin");
            MenuItem boutonModeUtilisateur = new MenuItem("Mode utilisateur");
            boutonModeAdmin.setOnAction(new ControleurModeAdmin(this));
            boutonModeUtilisateur.setOnAction(new ControleurModeUtilisateur(this));
            this.menuDeroulant.getItems().addAll(boutonProfil, boutonParametres, boutonAPropos, boutonModeAdmin, boutonModeUtilisateur, new SeparatorMenuItem(), boutonDeconnexion);
        }
        else{
            this.menuDeroulant.getItems().addAll(boutonProfil, boutonParametres, boutonAPropos, new SeparatorMenuItem(), boutonDeconnexion);
        }
        this.menuDeroulant.show(this.boutonMenu, javafx.geometry.Side.BOTTOM, 5, 5);
        
        

    }

    public Boite getBoiteSelectionneResultats(){
        return this.tableResultats.getSelectionModel().getSelectedItem();
    }

    public TableauCollection getBoiteSelectionneCollection(){
        return this.tableCollection.getSelectionModel().getSelectedItem();
    }

    public String getTextParametre(){
        return this.tfParametre.getText();
    }

    public String getTextParametre2(){
        return this.tfParametre2.getText();
    }

    public String getTextTri(){
        return this.comboTri.getValue();
    }

    public String getTextBarreRecherche(){
        return this.barreRecherche.getText();
    }

    public String getTextSelectionRecherche(){
        return this.comboFiltres.getValue();
    }

    public void setTableResultats(ObservableList<Boite> listeDonnees){
        this.tableResultats.setItems(listeDonnees);
    }

    public void setTableCollection(ObservableList<TableauCollection> listeDonnees){
        this.tableCollection.setItems(listeDonnees);
    }

    public String getPromptTextParametre(){
        return this.tfParametre.getPromptText();
    }

    public ConnexionAppli getMaConnexion(){
        return this.connexionAppli;
    }

    public void modeCollection(){
        this.root.setTop(this.titre("Ma Collection", true, false));
        this.root.setCenter(this.pageCollection());
    }

    public void modeCreerBoite(){
        this.root.setTop(this.titre("Créez votre Boîte", true, false));
        this.root.setCenter(this.pageCreation());
    }

    public void modeConnexion() {
        this.tfIdentifiant.clear();
        this.pfMdp.clear();
        desactiverLogo();
        this.root.setTop(titre("Authentification",false,false));
        this.root.setCenter(pageConnection());
    }

    public void modeAccueil(){
        this.root.setTop(this.titre("Accueil", false, true));
        this.root.setCenter(this.pageAccueil());
    }

    public void modeRecherche(){
        this.root.setTop(this.titre("Recherche",true,false));
        this.root.setCenter(this.pageRecherche());

    }
    public void modeImporter(){
        this.root.setTop(this.titre("Importer des boites", true, false));
        this.root.setCenter(this.pageImporter());
    }

    public void modeImporterParTheme(){
        this.root.setTop(this.titre("Importer des boites", true, false));
        this.root.setCenter(this.pageImporterPar("thème"));
    }
    public void modeImporterParBrique(){
        this.root.setTop(this.titre("Importer des boites", true, false));
        this.root.setCenter(this.pageImporterPar("brique"));
    }
    public void modeImporterParNum(){
        this.root.setTop(this.titre("Importer des boites", true, false));
        this.root.setCenter(this.pageImporterPar("num"));
    }
    public void modeImporterParPiece(){
        this.root.setTop(this.titre("Importer des boites", true, false));
        this.root.setCenter(this.pageImporterPar("pièce"));
    }

    public void modeAdmin() {
        this.root.setTop(titre("Briqu’IUT’O - Administration", true, false)); 
        this.pageAdmin = new PageAdmin(this);
        this.root.setCenter(this.pageAdmin);
        this.activerLogo();
    }


    public Catalogue getMonCatalogue() {
        return this.monCatalogue;
    }

    public Collection getCollection(){
        return this.collection;
    }

}

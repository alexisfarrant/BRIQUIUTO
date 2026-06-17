package fr.univorleans.iut45.briquiuto.interfaceutilisateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.application.Application;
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
import java.util.List;
import javax.swing.ButtonGroup;

import fr.univorleans.iut45.briquiuto.Controleurs.*;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;

import java.util.Arrays;
import java.io.File;
import java.util.ArrayList;



public class BriquIutO extends Application {
    private Button boutonMenu;
    private Button boutonCollection;
    private Button boutonMaison;
    private TextField tfIdentifiant;
    private PasswordField pfMdp;
    private Button boutonRecherche;
    private Button boutonCreerBoite;
    private Button boutonImporterBoite;
    private ConnexionAppli connexionAppli;
    private Stage stage = new Stage();
    private BorderPane root;
    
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
    }

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        
        this.root = new BorderPane();
        this.root.setStyle("-fx-background-color: white;");
        
        this.root.setTop(titreAuthentification());
        this.root.setCenter(pageConnection()); 
        
        Scene scene = new Scene(this.root);
        
        primaryStage.setTitle("Briqu'IUT'O");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    private Scene laScene(Pane p){
        BorderPane fenetre = new BorderPane();
        HBox banniere = this.titreAuthentification();
        
        fenetre.setTop(banniere);
        //StackPane pageCo = pageConnection();
        //fenetre.setCenter(pageCo);
        //fenetre.setMargin(pageCo, new Insets(5));
        return new Scene(p, 700, 450);
        
    }  

    private HBox titreAuthentification() {
    HBox banniere = new HBox();
    banniere.setAlignment(Pos.CENTER_LEFT);
    banniere.setStyle(
        "-fx-background-color: #FCE2A6;" +
        "-fx-padding: 50px 30px 50px 30px;"
    );
    ImageView imgLogo = new ImageView("file:img/logo.png");
    imgLogo.setFitHeight(55); 
    imgLogo.setPreserveRatio(true);
    Label title = new Label("Briqu'IUT'O");
    title.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: black;");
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
    HBox.setHgrow(espaceGauche, Priority.ALWAYS);
    HBox.setHgrow(espaceDroite, Priority.ALWAYS);
    banniere.getChildren().addAll(imgLogo, espaceGauche, title, espaceDroite, this.boutonMenu);
    return banniere;
    }

    private HBox titreAccueil() {
        HBox banniere = new HBox();
        banniere.setAlignment(Pos.CENTER_LEFT);
        banniere.setStyle(
        "-fx-background-color: #FCE2A6;" +
        "-fx-padding: 50px 30px 50px 30px;"
        );
        ImageView imgLogo = new ImageView("file:img/logo.png");
        imgLogo.setFitHeight(55); 
        imgLogo.setPreserveRatio(true);
        Label title = new Label("Accueil");
        title.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: black;");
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
        Region espaceGauche = new Region();
        Region espaceDroite = new Region();
        Region espaceApresCollection = new Region();
        espaceApresCollection.setMinWidth(80);
        espaceApresCollection.setPrefWidth(80);
        HBox.setHgrow(espaceGauche, Priority.ALWAYS);
        HBox.setHgrow(espaceDroite, Priority.ALWAYS);
        banniere.getChildren().addAll(imgLogo, espaceGauche, title, espaceDroite, this.boutonCollection, espaceApresCollection, this.boutonMenu);
        return banniere;
        }

        private HBox titreCreerBoite() {
        HBox banniere = new HBox();
        banniere.setAlignment(Pos.CENTER_LEFT);
        banniere.setStyle(
        "-fx-background-color: #FCE2A6;" +
        "-fx-padding: 50px 30px 50px 30px;"
        );
        ImageView imgLogo = new ImageView("file:img/logo.png");
        imgLogo.setFitHeight(55); 
        imgLogo.setPreserveRatio(true);
        Label title = new Label("Créez votre\nBoîte");
        title.setTextAlignment(TextAlignment.CENTER);
        title.setStyle("-fx-font-family: 'Segoe UI'; -fx-font-size: 38px; -fx-font-weight: bold; -fx-text-fill: black;");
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
        Region espaceGauche = new Region();
        Region espaceDroite = new Region();
        Region espaceApresMaison = new Region();
        espaceApresMaison.setMinWidth(80);
        espaceApresMaison.setPrefWidth(80);
        HBox.setHgrow(espaceGauche, Priority.ALWAYS);
        HBox.setHgrow(espaceDroite, Priority.ALWAYS);
        banniere.getChildren().addAll(imgLogo, espaceGauche, title, espaceDroite, this.boutonMaison, espaceApresMaison, this.boutonMenu);
        return banniere;
        }

    

    private StackPane pageConnection(){ //**Saisir des préventions d'alertes+Bouton griser tant que tf pas remplis */
        StackPane p = new StackPane();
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
        "-fx-border-radius: 25px;"
        );
        inscrire.setStyle(
        "-fx-border-color: #000000;"+
        "-fx-border-radius: 25px;"+
        "-fx-padding: 0;"
        );
        boutonConnecter.setOnAction(new ControleurConnexion(this.connexionAppli, this));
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


        choix.getChildren().addAll(this.boutonRecherche, this.boutonCreerBoite, this.boutonImporterBoite);
        choix.setAlignment(Pos.CENTER);
        choix.setSpacing(paddingBoutons);
        accueil.getChildren().add(choix);
        

        gridPane.getChildren().add(accueil);
        gridPane.setAlignment(Pos.CENTER);
        return gridPane;
    }

    private GridPane pageRecherche() {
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
    
    TextField barreRecherche = new TextField();
    barreRecherche.setPromptText("Entrez votre recherche...");
    barreRecherche.setPrefWidth(400);
    
    Button boutonValiderRecherche = new Button("Rechercher");
    boutonValiderRecherche.setStyle("-fx-background-color: #F47A13; -fx-text-fill: white; -fx-font-weight: bold;");
    
    zoneRecherche.getChildren().addAll(barreRecherche, boutonValiderRecherche);
    laPage.add(zoneRecherche, 0, 1);

    HBox zoneFiltres = new HBox(15);
    zoneFiltres.setAlignment(Pos.CENTER_LEFT);
    
    Label filtrerPar = new Label("Filtrer par :");
    filtrerPar.setStyle("-fx-font-weight: bold;");
    
    ComboBox<String> comboFiltres = new ComboBox<>();
    comboFiltres.getItems().addAll("Tous", "Par Thème", "Par Brique", "Par Numéro");
    comboFiltres.setValue("Tous");
    
    zoneFiltres.getChildren().addAll(filtrerPar, comboFiltres);
    laPage.add(zoneFiltres, 0, 2);

    TableView<String> tableResultats = new TableView<>();
    tableResultats.setPrefWidth(600);
    tableResultats.setPrefHeight(300);
    
    TableColumn<String, String> colonneNom = new TableColumn<>("Nom");
    colonneNom.setPrefWidth(150);
    TableColumn<String, String> colonneTheme = new TableColumn<>("Thème");
    colonneTheme.setPrefWidth(150);
    TableColumn<String, String> colonneNbPiece = new TableColumn<>("Pièces");
    colonneNbPiece.setPrefWidth(150);
    TableColumn<String, String> colonneAnnee = new TableColumn<>("Année");
    colonneAnnee.setPrefWidth(150);
    String styleOrangePastel = "-fx-background-color: #FFF2E6; -fx-alignment: CENTER-LEFT;";
String styleBlanc = "-fx-background-color: #FFFFFF; -fx-alignment: CENTER-LEFT;";

colonneNom.setStyle(styleOrangePastel + " -fx-font-weight: bold;"); // En gras pour le nom
colonneTheme.setStyle(styleBlanc);
colonneNbPiece.setStyle(styleOrangePastel);
colonneAnnee.setStyle(styleBlanc);

// 2. Pour styliser les entêtes (les titres en haut) en orange flashy avec texte blanc :
tableResultats.setStyle(
    ".column-header { -fx-background-color: #F47A13; }" +
    ".column-header .label { -fx-text-fill: white; -fx-font-weight: bold; }"
);
    
    tableResultats.getColumns().addAll(colonneNom, colonneTheme,colonneNbPiece,colonneAnnee);
    tableResultats.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    tableResultats.setPlaceholder(new Label("Aucun résultat ne correspond à votre recherche."));
    
    laPage.add(tableResultats, 0, 3);

    return laPage;
    }

    public void modeConnexion() {
    this.tfIdentifiant.clear();
    this.pfMdp.clear();
    this.root.setTop(titreAuthentification());
    this.root.setCenter(pageConnection());
}

    public void modeAccueil(){
        this.root.setTop(this.titreAccueil());
        this.root.setCenter(this.pageAccueil());
    }

    public void modeRecherche(){
        this.root.setTop(this.titreAuthentification());
        this.root.setCenter(this.pageRecherche());
    }
}

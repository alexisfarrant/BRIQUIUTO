package fr.univorleans.iut45.briquiuto.interfaceutilisateur;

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
import java.util.Arrays;
import java.io.File;
import java.util.ArrayList;



public class BriquIutO extends Application {
    private Button boutonMenu;
    private TextField tfIdentifiant;
    private PasswordField pfMdp;
    private Button boutonRecherche;
    private Button boutonCreerBoite;
    private Button boutonImporterBoite;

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
        this.boutonMenu = new Button("Menu");
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setTop(titre());
        root.setCenter(pageAccueil());
        Scene scene = laScene(root);
        primaryStage.setTitle("Briqu'IUT'O");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    private Scene laScene(Pane p){
        BorderPane fenetre = new BorderPane();
        BorderPane banniere = this.titre();
        banniere.setStyle("-fx-background-color: lightblue");
        fenetre.setTop(banniere);
        GridPane pageAccueil = pageAccueil();
        //StackPane pageCo = pageConnection();
        fenetre.setCenter(pageAccueil);
        //fenetre.setMargin(pageCo, new Insets(5));
        return new Scene(p, 700, 450);
    }  
    private BorderPane titre(){
        BorderPane banniere = new BorderPane();
        ImageView imgLogo = new ImageView("file:img/logo.webp");
        Label title = new Label("Briqu'IUT'O");
        title.setTextAlignment(TextAlignment.CENTER);
        banniere.setLeft(imgLogo);
        banniere.setCenter(title);
        banniere.setRight(this.boutonMenu);
        banniere.setMaxHeight(350);
        banniere.setPrefHeight(200);
        return banniere;
    }

    private StackPane pageConnection(){ //**Saisir des préventions d'alertes+Bouton griser tant que tf pas remplis */
        StackPane p = new StackPane();
        VBox authentification = new VBox(15);
        Text bienvenue = new Text("Bienvenue, veuillez vous\nauthentifier ");
        bienvenue.setTextAlignment(TextAlignment.CENTER);
        this.tfIdentifiant = new TextField();
        this.tfIdentifiant.setPromptText("Identifiant");
        this.pfMdp = new PasswordField();
        this.pfMdp.setPromptText("Mot de passe");
        HBox rep = new HBox(16);
        Button Connecter = new Button("Se connecter");
        Button inscrire = new Button("S'inscrire");
        rep.getChildren().add(inscrire);
        rep.getChildren().add(Connecter);
        authentification.getChildren().add(bienvenue);
        authentification.getChildren().add(this.tfIdentifiant);
        authentification.getChildren().add(this.pfMdp);
        authentification.getChildren().add(rep);
        this.pfMdp.setMaxWidth(200);
        this.tfIdentifiant.setMaxWidth(200);
        this.tfIdentifiant.setPrefWidth(200);
        this.pfMdp.setPrefWidth(200);
        Connecter.setPrefWidth(117);
        inscrire.setPrefWidth(117);
        Connecter.setMaxWidth(250);
        inscrire.setMaxWidth(250);
        authentification.setAlignment(Pos.CENTER);
        rep.setAlignment(Pos.CENTER);
        Connecter.disableProperty().bind(this.tfIdentifiant.textProperty().isEmpty().or(this.pfMdp.textProperty().isEmpty()));
        inscrire.disableProperty().bind(this.tfIdentifiant.textProperty().isEmpty().or(this.pfMdp.textProperty().isEmpty()));
        p.setMargin(authentification, new Insets(100));
        p.getChildren().add(authentification);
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
}

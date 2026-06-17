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

import fr.univorleans.iut45.briquiuto.Controleurs.ControleurConnexion;
import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.ConnexionAppli;

import java.util.Arrays;
import java.io.File;
import java.util.ArrayList;



public class BriquIutO extends Application {
    private Button boutonMenu;
    private TextField tfIdentifiant;
    private PasswordField pfMdp;
    private ConnexionAppli connexionAppli;
    private Stage stage= new Stage();
    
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

    }

    @Override
    public void start(Stage stage) {
        this.stage=stage;
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");
        root.setTop(titre());
        root.setCenter(pageConnection());
        Scene scene = laScene(root);
        stage.setTitle("Briqu'IUT'O");
        stage.setScene(scene);
        stage.show();
    }

    private Scene laScene(Pane p){
        BorderPane fenetre = new BorderPane();
        HBox banniere = this.titre();
        fenetre.setTop(banniere);
        StackPane pageCo = pageConnection();
        fenetre.setCenter(pageCo);
        fenetre.setMargin(pageCo, new Insets(5));
        return new Scene(p, 700, 450);
    }  
    private HBox titre() {
    HBox banniere = new HBox();
    banniere.setAlignment(Pos.CENTER_LEFT);
    banniere.setStyle(
        "-fx-background-color: #FCE2A6;" +
        "-fx-padding: 15px 30px 15px 30px;"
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
        // boutonConnecter.setOnAction(new ControleurConnexion(this.connexionAppli, this));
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
        GridPane gridPane = new GridPane();
        VBox accueil = new VBox();
        Text fonctionnalite = new Text("Fonctionnalités");
        accueil.getChildren().add(fonctionnalite);


        gridPane.getChildren().add(accueil);
        return gridPane;
    }
}

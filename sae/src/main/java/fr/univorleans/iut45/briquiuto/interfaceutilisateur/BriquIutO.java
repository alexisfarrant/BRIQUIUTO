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
        GridPane gridPane = new GridPane();
        VBox accueil = new VBox();
        Text fonctionnalite = new Text("Fonctionnalités");
        accueil.getChildren().add(fonctionnalite);


        gridPane.getChildren().add(accueil);
        return gridPane;
    }
}

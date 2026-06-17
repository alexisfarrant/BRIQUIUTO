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

    @Override
    public void init() {

    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setTop(titre());
        root.setCenter(pageConnection());
        Scene scene = laScene(root);
        primaryStage.setTitle("Briqu'IUT'O");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Scene laScene(Pane p){
        BorderPane fenetre = new BorderPane();
        BorderPane banniere = this.titre();
        banniere.setStyle("-fx-background-color: lightorange");
        fenetre.setTop(banniere);
        StackPane pageCo = pageConnection();
        fenetre.setCenter(pageCo);
        fenetre.setMargin(pageCo, new Insets(5));
        return new Scene(p, 700, 450);
    }  
    private BorderPane titre(){
        BorderPane banniere = new BorderPane();
        this.boutonMenu = new Button("Menu");
        ImageView imgLogo = new ImageView("file:img/logo.webp");
        Label title = new Label("Briqu'IUT'O");
        title.setTextAlignment(TextAlignment.CENTER);
        banniere.setLeft(imgLogo);
        banniere.setCenter(title);
        banniere.setRight(this.boutonMenu);
        return banniere;
    }

    private StackPane pageConnection(){ //**Saisir des préventions d'alertes+Bouton griser tant que tf pas remplis */
        StackPane p = new StackPane();
        VBox authentification = new VBox(15);
        Text bienvenue = new Text("Bienvenue, veuillez vous\nauthentifier ");
        bienvenue.maxHeight(500);
        bienvenue.setTextAlignment(TextAlignment.CENTER);
        TextField id = new TextField();
        id.setPromptText("Identifiant");
        PasswordField mdp = new PasswordField();
        mdp.setPromptText("Mot de passe");
        HBox rep = new HBox(16);
        Button Connecter = new Button("Se connecter");
        Button inscrire = new Button("S'inscrire");
        rep.getChildren().add(inscrire);
        rep.getChildren().add(Connecter);
        authentification.getChildren().add(bienvenue);
        authentification.getChildren().add(id);
        authentification.getChildren().add(mdp);
        authentification.getChildren().add(rep);
        mdp.setMaxWidth(200);
        id.setMaxWidth(200);
        id.setPrefWidth(200);
        mdp.setPrefWidth(200);
        Connecter.setPrefWidth(117);
        inscrire.setPrefWidth(117);
        Connecter.setMaxWidth(250);
        inscrire.setMaxWidth(250);
        authentification.setAlignment(Pos.CENTER);
        rep.setAlignment(Pos.CENTER);
        Connecter.disableProperty().bind(id.textProperty().isEmpty().or(mdp.textProperty().isEmpty()));
        inscrire.disableProperty().bind(id.textProperty().isEmpty().or(mdp.textProperty().isEmpty()));
        p.setMargin(authentification, new Insets(100));
        p.getChildren().add(authentification);
        return p;
    }
}

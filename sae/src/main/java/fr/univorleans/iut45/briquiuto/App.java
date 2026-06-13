package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.sql.*;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();

        var label = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        var scene = new Scene(new StackPane(label), 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        try {
            ConnexionMySQL connexion = new ConnexionMySQL();
            connexion.connecter("localhost", "LEGO", "root", "secret");
            launch();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
       
    }

}
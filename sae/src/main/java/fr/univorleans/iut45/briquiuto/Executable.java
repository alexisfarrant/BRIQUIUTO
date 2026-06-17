package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.BriquIutO;
import javafx.application.Application;
public class Executable {
    public static void main(String[] args) {
        try {
            Catalogue catalogue = new Catalogue();
            Application.launch(BriquIutO.class, args);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
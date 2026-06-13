package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;

public class Executable {
    public static void main(String[] args) {
        try {
            ConnexionMySQL connexion = new ConnexionMySQL();
            connexion.connecter("localhost", "LEGO", "root", "secret");
            System.out.println("Connexion réussie !");
            Catalogue catalogue = new Catalogue(connexion);
            catalogue.chargerBoite("3054-1");
            System.out.println(catalogue.getContenuBoitesGestionnaireBoite());
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
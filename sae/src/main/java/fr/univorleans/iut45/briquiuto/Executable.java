package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;
import fr.univorleans.iut45.briquiuto.interfaceutilisateur.InterfaceUtilisateur;
public class Executable {
    public static void main(String[] args) {
        try {
            ConnexionMySQL connexion = new ConnexionMySQL();
            connexion.connecter("servinfo-maria", "LEGO", "o22506000", "o22506000");
            System.out.println("Connexion réussie !");
            Catalogue catalogue = new Catalogue(connexion);
            InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur(catalogue);
            interfaceUtilisateur.lancer();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
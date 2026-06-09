package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;

import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireTheme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Year;
import java.util.ArrayList;
import java.sql.*;
public class Catalogue {

    GestionnaireTheme gthemes;
    GestionnaireBoite gboites;
    ConnexionMySQL laConnexion;
    Statement st;

    public Catalogue(ConnexionMySQL laConnexion){
        this.gthemes = new GestionnaireTheme();
        this.gboites = new GestionnaireBoite();
        this.laConnexion=laConnexion;
    }

    public Catalogue(Connection connexion){
        this.gthemes = new GestionnaireTheme();
        this.gboites = new GestionnaireBoite();
        this.laConnexion = connexion;
        chargerBaseDeDonnees();
    }
    
    public List<Boite> rechercheBoiteParTheme(Theme theme){
        return this.gboites.getBoiteByTheme(theme);
    }

    public void composerBoitePersonnalise(String nom, List<Piece> pieces){
        BoitePersonnalisee nouv = new BoitePersonnalisee(nom, pieces, Year.now().getValue(), pieces.size(), null, null);
        this.gboites.ajouterBoite(nouv);
    }

    public String getResultat(String requete){
    }

    private void chargerBaseDeDonnees(){
        if (this.laConnexion == null) {
            return;
        }

        try {
            PreparedStatement psThemes = this.laConnexion.prepareStatement(
                    "SELECT idTheme, nomTheme FROM THEME");
            ResultSet rsThemes = psThemes.executeQuery();
            while (rsThemes.next()) {
                int id = rsThemes.getInt("idTheme");
                String nom = rsThemes.getString("nomTheme");
                Theme theme = new Theme(id, nom);
                this.gthemes.ajouterTheme(theme);
            }
            rsThemes.close();
            psThemes.close();

            PreparedStatement psBoites = this.laConnexion.prepareStatement(
                    "SELECT idBoite, nomBoite, annee, nbPieces, idTheme FROM BOITE");
            ResultSet rsBoites = psBoites.executeQuery();
            while (rsBoites.next()) {
                int id = rsBoites.getInt("idBoite");
                String nom = rsBoites.getString("nomBoite");
                int annee = rsBoites.getInt("annee");
                int nbPieces = rsBoites.getInt("nbPieces");
                int themeId = rsBoites.getInt("idTheme");
                Theme theme = this.gthemes.getThemeById(themeId);
                Boite boite = new Boite(id, nom, annee, nbPieces, theme);
                this.gboites.ajouterBoite(boite);
            }
            rsBoites.close();
            psBoites.close();
        } catch (SQLException e) {
            System.out.println("y'a un problème la je crois");
        }
    }
}

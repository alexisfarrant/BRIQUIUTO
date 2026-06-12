package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;

import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireBoite;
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

    private void chargerThemes(){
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
    }
    private void chargerBoites(){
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
    }

    private void chargerCouleur(){
        PreparedStatement psCouleurs = this.laConnexion.prepareStatement(
            "SELECT idCouleur, nomCouleur FROM COULEUR");
        ResultSet rsCouleurs = psCouleurs.executeQuery();
        while (rsCouleurs.next()) {
            int id = rsCouleurs.getInt("idCouleur");
            String nom = rsCouleurs.getString("nomCouleur");
            Couleur couleur = new Couleur(id, nom);
        }
        rsCouleurs.close();
        psCouleurs.close();
    }

    private void chargerPieces(){
         PreparedStatement psPieces = this.laConnexion.prepareStatement(
                    "SELECT idPiece, nomPiece, idCouleur FROM PIECE");
        ResultSet rsPieces = psPieces.executeQuery();
        while (rsPieces.next()) {
            int id = rsPieces.getInt("idPiece");
            String nom = rsPieces.getString("nomPiece");
            int couleurId = rsPieces.getInt("idCouleur");
        }
        rsPieces.close();
        psPieces.close();
    }

    private void chargerFig(){
        PreparedStatement psFigurines = this.laConnexion.prepareStatement(
            "SELECT idFigurine, nomFigurine FROM FIGURINE");
        ResultSet rsFigurines = psFigurines.executeQuery();
        while (rsFigurines.next()) {
            int id = rsFigurines.getInt("idFigurine");
            String nom = rsFigurines.getString("nomFigurine");
            Figurine figurine = new Figurine(id, nom);
             // Ajouter la figurine au gestionnaire approprié
        }
        rsFigurines.close();
        psFigurines.close();
    }

    private void chargerContenuP(){
        PreparedStatement psContenuP = this.laConnexion.prepareStatement(
            "SELECT idBoite, idPiece FROM CONTIENT_PIECE");
        ResultSet rsContenuP = psContenuP.executeQuery();
        while (rsContenuP.next()) {
            int boiteId = rsContenuP.getInt("idBoite");
            int pieceId = rsContenuP.getInt("idPiece");
            // Charger les relations boite-piece
        }
        rsContenuP.close();
        psContenuP.close();
    }

    private void chargerContenuF(){
        PreparedStatement psContenuF = this.laConnexion.prepareStatement(
            "SELECT idBoite, idFigurine FROM CONTIENT_FIGURINE");
        ResultSet rsContenuF = psContenuF.executeQuery();
        while (rsContenuF.next()) {
            int boiteId = rsContenuF.getInt("idBoite");
            int figurineId = rsContenuF.getInt("idFigurine");
        }
        rsContenuF.close();
        psContenuF.close();

    private void chargerContenuB(){
        try{
        PreparedStatement psContenuB = this.laConnexion.prepareStatement(
            "SELECT idBoite, idContenu FROM CONTIENT_BOITE");
        ResultSet rsContenuB = psContenuB.executeQuery();
        while (rsContenuB.next()) {
            int boiteId = rsContenuB.getInt("idBoite");
            int contenuId = rsContenuB.getInt("idContenu");
        }
        rsContenuB.close();
        psContenuB.close();
        } catch (SQLException e) {
            System.out.println("y'a un problème la je crois");
        }
    }
    }

    private void chargerBaseDeDonnees(){
        if (this.laConnexion == null) {
            return;
        }

        try {
            
           

 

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

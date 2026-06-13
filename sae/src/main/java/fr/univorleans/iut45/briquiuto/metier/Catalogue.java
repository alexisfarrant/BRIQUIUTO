package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;

import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireTheme;
import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireBoite;
import fr.univorleans.iut45.briquiuto.metier.BoitePersonnalisee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Year;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.sql.*;
import java.util.Set;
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

    public void composerBoitePersonnalise(String nom, List<ContenuPiece> pieces){
        PreparedStatement psMaxNumBoite = laConnexion.prepareStatement("SELECT MAX(SUBSTR(numboite, 1, INSTR(numboite, '-') - 1)) as numMax FROM BOITE");
        ResultSet rsMaxNumBoite = psMaxNumBoite.executeQuery();
        PreparedStatement psMaxNumContenu = laConnexion.prepareStatement("SELECT MAX(SUBSTR(idcont, 1, INSTR(idcont, '-') - 1)) as numMax FROM CONTENU");
        ResultSet rsMaxNumContenu = psMaxNumBoite.executeQuery();
        Set<ContenuPiece> lesPieces = new HashSet<>(pieces);
        Contenu contenu = new Contenu(rsMaxNumContenu.getInt("numMax")+1, 1, lesPieces, null, null, null, null);
        BoitePersonnalisee nouv = new BoitePersonnalisee(""+rsMaxNumBoite.getInt("numMax")+1, nom, Year.now().getValue(), pieces.size(), null, contenu);
        this.gboites.ajouterBoite(nouv);
    }

    public String getResultat(String requete){
    }
    public void chargerBoiteParTheme(String nomTheme){
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, T.idtheme as idthme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere FROM BOITE B JOIN THEME T ON B.idtheme = T.idtheme WHERE T.nomtheme = ?");
        ps.setString(1, nomTheme);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }

    public void chargerBoite(String idBoite){
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, T.idtheme as idthme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere FROM BOITE B JOIN THEME T ON B.idtheme = T.idtheme WHERE B.numboite = ?");
        ps.setString(1, idBoite);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }

    private void construireBoite(ResultSet rs){
        
        Theme theme = new Theme(rs.getInt("idtheme"), rs.getString("nomtheme"), rs.getInt("idtheme_pere"), null);
        this.gthemes.ajouterTheme(theme);

        // pour recuperer les informations des pieces de la boite
        PreparedStatement psPieces = this.laConnexion.prepareStatement("SELECT P.numpiece, P.nompiece, "+
            "C.idcat as idcat, C.nomcat as nomcat, "+
            "CL.idcoul as idcoul, CL.nomcoul as nomcoul, CL.RGB as RGB, CL.transparent as transparent, "+
            "CP.en_supplement as en_supplement, CP.quantitep as quantitep, "+
            "CO.idcont as idcont, CO.version as version FROM CONTENIRP CP "+
            "JOIN PIECE P ON CP.numpiece = P.numpiece "+
            "JOIN CATEGORIE C ON P.idcat = C.idcat "+
            "JOIN COULEUR CL ON CP.idcoul = CL.idcoul "+
            "JOIN CONTENU CO ON CP.idcont = CO.idcont "+
            "WHERE CO.numboite = ?");
        psPieces.setString(1, rs.getString("numboite"));
        ResultSet rsPieces = psPieces.executeQuery();
        Set<ContenuPiece> lesPieces = new HashSet<>();
        int idCont = 0;
        int version = 0;
        while (rsPieces.next()) {
            idCont = rsPieces.getInt("idcont");
            version = rsPieces.getInt("version");
            Categorie categorie = new Categorie(rsPieces.getInt("idcat"), rsPieces.getString("nomcat"));
            Piece piece = new Piece(rsPieces.getString("numpiece"), rsPieces.getString("nompiece"), categorie);
            Couleur couleur = new Couleur(rsPieces.getInt("idcoul"), rsPieces.getString("nomcoul"), rsPieces.getString("RGB"), rsPieces.getString("transparent").equals("t"));
            ContenuPiece contenuPiece = new ContenuPiece(rsPieces.getString("en_supplement").equals("t"), rsPieces.getInt("quantitep"), piece, couleur);
            lesPieces.add(contenuPiece);
            this.gboites.ajouterContenuPiece(contenuPiece);
            this.gboites.ajouterCategorie(categorie);
            this.gboites.ajouterCouleur(couleur);
            this.gboites.ajouterPiece(piece);
        }
        Contenu contenu = new Contenu(idCont, version, lesPieces, new HashMap<>(), new HashMap<>(), null, null);
            
        // pour recuperer les figurines contenue dans la boite
        PreparedStatement psFigurines = this.laConnexion.prepareStatement("SELECT F.idfig as idfig, F.nomfig as nomfig, F.nbparties as nbparties, "+
            "CF.quantitef as quantitef "+
            "FROM BOITE B "+
            "JOIN CONTENU CO ON CO.numboite = B.numboite "+
            "JOIN CONTENIRF CF ON CF.idcont = CO.idcont "+
            "JOIN FIGURINE F ON CF.idfig = F.idfig "+
            "WHERE CO.numboite = ?");
        psFigurines.setString(1, rs.getString("numboite"));
        ResultSet rsFigurines = psFigurines.executeQuery();
        while (rsFigurines.next()){
            Figurine figurine = new Figurine(rsFigurines.getInt("idfig"), rsFigurines.getString("nomfig"), rsFigurines.getInt("nbparties"));
            contenu.ajouterFigurine(figurine, rsFigurines.getInt("quantitef"));
            this.gboites.ajouterFigurine(figurine);
        }

        // pour recuperer les informations de la figurine rattachée au contenu
        PreparedStatement psFigurineRattache = this.laConnexion.prepareStatement("SELECT F.idfig as idfig, F.nomfig as nomfig, F.nbparties as nbparties FROM CONTENU C JOIN FIGURINE F ON C.idfig = F.idfig WHERE numboite = ?");
        psFigurineRattache.setString(1, rs.getString("numboite"));
        ResultSet rsFigurineRattache = psFigurineRattache.executeQuery();
        while (rsFigurineRattache.next()){
            Figurine figurine = new Figurine(rsFigurineRattache.getInt("idfig"), rsFigurineRattache.getString("nomfig"), rsFigurineRattache.getInt("nbparties"));
            contenu.setFigurineRattache(figurine);
            this.gboites.ajouterFigurine(figurine);
        }

        // pour recuperer les informations des boites contenue dans la boite
        PreparedStatement psBoites = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "CB.quantiteb as quantiteb, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM CONTENIRB CB "+
            "JOIN BOITE B ON CB.numboite = B.numboite "+
            "WHERE CB.idcont = ?");
        psBoites.setInt(1, idCont);
        ResultSet rsBoites = psBoites.executeQuery();

        while (rsBoites.next()){
            Theme themeBoiteContenu = new Theme(rsBoites.getInt("idtheme"), rsBoites.getString("nomtheme"), rsBoites.getInt("idtheme_pere"), null);
            Boite boiteContenu = new Boite(rsBoites.getString("numboite"), rsBoites.getString("nomboite"), rsBoites.getInt("annee"), rsBoites.getInt("nbpieces"), themeBoiteContenu,null);
            contenu.ajouterBoite(boiteContenu, rsBoites.getInt("quantiteb"));
            this.gboites.ajouterBoite(boiteContenu);
            this.gthemes.ajouterTheme(themeBoiteContenu);
        } 
        Boite boite = new Boite(rs.getString("numboite"), rs.getString("nomboite"), rs.getInt("annee"), rs.getInt("nbpieces"), theme,contenu);
        contenu.setBoiteRattache(boite);
        this.gboites.ajouterBoite(boite);
    }


    private void chargerBaseDeDonnees(ResultSet resultatRequette){ // <- toutes les informations d'une boite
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

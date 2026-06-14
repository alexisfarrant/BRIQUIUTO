package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireBoite;
import fr.univorleans.iut45.briquiuto.accesDonnees.GestionnaireTheme;
import fr.univorleans.iut45.briquiuto.metier.*;
import fr.univorleans.iut45.briquiuto.exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class BoiteTest {

    private GestionnaireTheme gthemes;
    private GestionnaireBoite gboites;
    private Catalogue catalogue;

    private Theme themeStarWars;
    private Theme themeMandalorian;
    private Theme themeNinjago;
    private Boite boite1;
    private Boite boite2;
    private Boite boite3;

    

    @Test
    void testrechercherBoitesParTheme(){
        gthemes = new GestionnaireTheme();
        gboites = new GestionnaireBoite();
        catalogue = new Catalogue(null); // pas de connexion BDD pour les tests
        catalogue.setGestionnaireThemes(gthemes);
        catalogue.setGestionnaireBoites(gboites);

        themeStarWars = new Theme(1, "Star Wars", 0);
        themeMandalorian = new Theme(2, "Mandalorian", 1);
        themeNinjago = new Theme(3, "Ninjago", 0);

        gthemes.ajouterTheme(themeStarWars);
        gthemes.ajouterTheme(themeMandalorian);
        gthemes.ajouterTheme(themeNinjago);

        boite1 = new Boite("75192", "Millennium Falcon", 2017, 7541, themeStarWars, null);
        boite2 = new Boite("75283", "Grogu", 2020, 286, themeMandalorian, null);
        boite3 = new Boite("60314", "Garmadon", 2022, 296, themeNinjago, null);

        gboites.ajouterBoite(boite1);
        gboites.ajouterBoite(boite2);
        gboites.ajouterBoite(boite3);

        List<Boite> resultat = catalogue.rechercherBoitesParTheme(themeStarWars);
        assertTrue(resultat.contains(boite1));
        assertTrue(resultat.contains(boite2));
        assertFalse(resultat.contains(boite3));

        Theme themeJsp = new Theme(67, "jsp", 0);
        List<Boite> resultat = catalogue.rechercherBoitesParTheme(themeJsp);
        assertTrue(resultat.isEmpty());
    }


    @Test
    void testcomposerBoitePersonnalisee(){
        Categorie cat = new Categorie(1, "Brique");
        Piece piece = new Piece("2007", "Brique 2x4", cat);
        Couleur couleur = new Couleur(1, "Rouge", "FF0000", false);
        gboites.ajouterPiece(piece);
        gboites.ajouterCouleur(couleur);
        ContenuPiece cp = new ContenuPiece(false, 2, piece, couleur);
        gboites.ajouterContenuPiece(cp);

        Set<ContenuPiece> pieces = new HashSet<>();
        pieces.add(cp);

        catalogue.composerBoitePersonnalise("maBoite", pieces);
        assertNotNull(gboites.getBoiteByNom("maBoite"));
        assertFalse(gboites.getBoiteByNom("maBoite").isEmpty());

        try{
            catalogue.composerBoitePersonnalise("MaBoite", pieces);
        }
        catch( ExceptionBoiteDejaExistante e){ return "Tout est bon"}
    }

    @Test
    void composerBoitePersonnalisee_pieceInexistantLeveException() {
        Categorie cat = new Categorie(1, "Brique");
        Piece piece = new Piece("INCONNUE", "Piece inconnue", cat);
        Couleur couleur = new Couleur(1, "Rouge", "FF0000", false);
        ContenuPiece cp = new ContenuPiece(false, 1, piece, couleur);


        Set<ContenuPiece> pieces = new HashSet<>();
        pieces.add(cp);

        try{catalogue.composerBoitePersonnalise("BoiteInvalide", pieces)}
        catch(ExceptionPiecePasCharger e){ return "test est bon"}
    }

    @Test
    void boite_marquerCompleteIncomplete() {
        gthemes = new GestionnaireTheme();
        gboites = new GestionnaireBoite();
        catalogue = new Catalogue(null);
        catalogue.setGestionnaireThemes(gthemes);
        catalogue.setGestionnaireBoites(gboites);

        themeStarWars = new Theme(1, "Star Wars", 0);
        themeMandalorian = new Theme(2, "Mandalorian", 1);
        themeNinjago = new Theme(3, "Ninjago", 0);

        gthemes.ajouterTheme(themeStarWars);
        gthemes.ajouterTheme(themeMandalorian);
        gthemes.ajouterTheme(themeNinjago);

        boite1 = new Boite("75192", "Millennium Falcon", 2017, 7541, themeStarWars, null);
        boite2 = new Boite("75283", "Grogu", 2020, 286, themeMandalorian, null);
        boite3 = new Boite("60314", "Garmadon", 2022, 296, themeNinjago, null);

        gboites.ajouterBoite(boite1);
        gboites.ajouterBoite(boite2);
        gboites.ajouterBoite(boite3);

        assertFalse(boite1.isComplete());
        boite1.marquerCompleteIncomplete();
        assertTrue(boite1.isComplete());
        boite1.marquerCompleteIncomplete();
        assertFalse(boite1.isComplete());
    }

    @Test
    void boite_equals() {
        gthemes = new GestionnaireTheme();
        gboites = new GestionnaireBoite();
        catalogue = new Catalogue(null);
        catalogue.setGestionnaireThemes(gthemes);
        catalogue.setGestionnaireBoites(gboites);

        themeStarWars = new Theme(1, "Star Wars", 0);
        themeMandalorian = new Theme(2, "Mandalorian", 1);
        themeNinjago = new Theme(3, "Ninjago", 0);

        gthemes.ajouterTheme(themeStarWars);
        gthemes.ajouterTheme(themeMandalorian);
        gthemes.ajouterTheme(themeNinjago);

        boite1 = new Boite("75192", "Millennium Falcon", 2017, 7541, themeStarWars, null);
        boite2 = new Boite("75283", "Grogu", 2020, 286, themeMandalorian, null);
        boite3 = new Boite("60314", "Garmadon", 2022, 296, themeNinjago, null);

        gboites.ajouterBoite(boite1);
        gboites.ajouterBoite(boite2);
        gboites.ajouterBoite(boite3);

        Boite copie = new Boite("75192", "COPIEUR", 2020, 100, themeNinjago, null);
        assertEquals(boite1, copie);
        assertNotEquals(boite1, null);
    }
}
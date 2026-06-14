package fr.univorleans.iut45.briquiuto;

import fr.univorleans.iut45.briquiuto.accesDonnees.Catalogue;
import fr.univorleans.iut45.briquiuto.metier.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.*;

class CatalogueTest {

    private Catalogue catalogue;
    private Theme themesw;
    private Theme themecw;
    private Theme themeville;
    private Piece piece1;
    private Piece piece2;
    private Couleur rouge;
    private Couleur bleu;
    private Categorie cat;
    private ContenuPiece cp1;
    private ContenuPiece cp2;
    private Boite boite1;  
    private Boite boite2;  
    private Boite boite3;  

    @Test
    void testRechercherBoitesParTheme() throws SQLException, ClassNotFoundException{
        ConnexionMySQL connexion = new ConnexionMySQL();
        connexion.connecter("localhost", "LEGO", "root", "secret");
        catalogue = new Catalogue(connexion);

        themesw = new Theme(1, "starwars", 0);
        themecw = new Theme(2, "clonewars", 1);   
        themeville = new Theme(3, "ville", 0);

        catalogue.getGestionnaireThemes().ajouterTheme(themesw);
        catalogue.getGestionnaireThemes().ajouterTheme(themecw);
        catalogue.getGestionnaireThemes().ajouterTheme(themeville);

        cat = new Categorie(1, "brique");
        rouge = new Couleur(1, "rouge", "ff0000", false);
        bleu = new Couleur(2, "bleu", "0000ff", false);
        piece1 = new Piece("p1", "brique2x4", cat);
        piece2 = new Piece("p2", "brique2x2", cat);

        cp1 = new ContenuPiece(false, 2, piece1, rouge);
        cp2 = new ContenuPiece(false, 4, piece2, bleu);

        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp1);
        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp2);
        catalogue.getGestionnaireBoites().ajouterPiece(piece1);
        catalogue.getGestionnaireBoites().ajouterPiece(piece2);
        catalogue.getGestionnaireBoites().ajouterCouleur(rouge);
        catalogue.getGestionnaireBoites().ajouterCouleur(bleu);

        Set<ContenuPiece> pb1 = new HashSet<ContenuPiece>();
        pb1.add(cp1);
        Contenu cont1 = new Contenu(1, 1, pb1, new HashMap<>(), new HashMap<>(), null, null);
        boite1 = new Boite("sw1", "starwars1", 2020, 1, themesw, cont1);
        cont1.setBoiteRattache(boite1);

        Set<ContenuPiece> pb2 = new HashSet<ContenuPiece>();
        pb2.add(cp1);
        pb2.add(cp2);
        Contenu cont2 = new Contenu(2, 1, pb2, new HashMap<>(), new HashMap<>(), null, null);
        boite2 = new Boite("sw2", "clonewars1", 2020, 2, themecw, cont2);
        cont2.setBoiteRattache(boite2);

        Set<ContenuPiece> pb3 = new HashSet<ContenuPiece>();
        pb3.add(cp2);
        Contenu cont3 = new Contenu(3, 1, pb3, new HashMap<>(), new HashMap<>(), null, null);
        boite3 = new Boite("vil1", "ville1", 2020, 3, themeville, cont3);
        cont3.setBoiteRattache(boite3);

        catalogue.getGestionnaireBoites().ajouterBoite(boite1);
        catalogue.getGestionnaireBoites().ajouterBoite(boite2);
        catalogue.getGestionnaireBoites().ajouterBoite(boite3);

        List<Boite> res = catalogue.rechercherBoitesParTheme(themesw);
        assertTrue(res.contains(boite1));
        assertTrue(res.contains(boite2));
        assertFalse(res.contains(boite3));

        res = catalogue.rechercherBoitesParTheme(themecw);
        assertTrue(res.contains(boite2));
        assertFalse(res.contains(boite1));

        Theme themechateau = new Theme(4, "chateau", 0);
        catalogue.getGestionnaireThemes().ajouterTheme(themechateau);
        res = catalogue.rechercherBoitesParTheme(themechateau);
        assertNotNull(res);
        assertTrue(res.isEmpty());
    }

    @Test
    void testComposerBoitePersonnalisee() throws SQLException, ClassNotFoundException{
        ConnexionMySQL connexion = new ConnexionMySQL();
        connexion.connecter("localhost", "LEGO", "root", "secret");
        catalogue = new Catalogue(connexion);

        themesw = new Theme(1, "starwars", 0);
        themecw = new Theme(2, "clonewars", 1);   
        themeville = new Theme(3, "ville", 0);

        catalogue.getGestionnaireThemes().ajouterTheme(themesw);
        catalogue.getGestionnaireThemes().ajouterTheme(themecw);
        catalogue.getGestionnaireThemes().ajouterTheme(themeville);

        cat = new Categorie(1, "brique");
        rouge = new Couleur(1, "rouge", "ff0000", false);
        bleu = new Couleur(2, "bleu", "0000ff", false);
        piece1 = new Piece("p1", "brique2x4", cat);
        piece2 = new Piece("p2", "brique2x2", cat);

        cp1 = new ContenuPiece(false, 2, piece1, rouge);
        cp2 = new ContenuPiece(false, 4, piece2, bleu);

        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp1);
        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp2);
        catalogue.getGestionnaireBoites().ajouterPiece(piece1);
        catalogue.getGestionnaireBoites().ajouterPiece(piece2);
        catalogue.getGestionnaireBoites().ajouterCouleur(rouge);
        catalogue.getGestionnaireBoites().ajouterCouleur(bleu);

        Set<ContenuPiece> pb1 = new HashSet<ContenuPiece>();
        pb1.add(cp1);
        Contenu cont1 = new Contenu(1, 1, pb1, new HashMap<>(), new HashMap<>(), null, null);
        boite1 = new Boite("sw1", "starwars1", 2020, 1, themesw, cont1);
        cont1.setBoiteRattache(boite1);

        Set<ContenuPiece> pb2 = new HashSet<ContenuPiece>();
        pb2.add(cp1);
        pb2.add(cp2);
        Contenu cont2 = new Contenu(2, 1, pb2, new HashMap<>(), new HashMap<>(), null, null);
        boite2 = new Boite("sw2", "clonewars1", 2020, 2, themecw, cont2);
        cont2.setBoiteRattache(boite2);

        Set<ContenuPiece> pb3 = new HashSet<ContenuPiece>();
        pb3.add(cp2);
        Contenu cont3 = new Contenu(3, 1, pb3, new HashMap<>(), new HashMap<>(), null, null);
        boite3 = new Boite("vil1", "ville1", 2020, 3, themeville, cont3);
        cont3.setBoiteRattache(boite3);

        catalogue.getGestionnaireBoites().ajouterBoite(boite1);
        catalogue.getGestionnaireBoites().ajouterBoite(boite2);
        catalogue.getGestionnaireBoites().ajouterBoite(boite3);

        Set<ContenuPiece> p = new HashSet<ContenuPiece>();
        p.add(cp1);
        p.add(cp2);
        Contenu cont = new Contenu(4, 1, p, new HashMap<>(), new HashMap<>(), null, null);
        BoitePersonnalisee bp = new BoitePersonnalisee("perso1", "boite2", 2024, 2, null, cont);
        cont.setBoiteRattache(bp);

        catalogue.getGestionnaireBoites().ajouterBoite(bp);
        Set<Boite> toutes = catalogue.getGestionnaireBoites().getAllBoites();
        assertTrue(toutes.contains(bp));

        Set<ContenuPiece> psel = new HashSet<ContenuPiece>();
        psel.add(cp1);
        psel.add(cp2);
        boolean ok = catalogue.getGestionnaireBoites().isToutesLesPiecesExistante(psel);
        assertTrue(ok);

        Piece pinc = new Piece("pinc", "inconnue", cat);
        Couleur vert = new Couleur(3, "vert", "00ff00", false);
        ContenuPiece cpinc = new ContenuPiece(false, 1, pinc, vert);

        Set<ContenuPiece> pavecinc = new HashSet<ContenuPiece>();
        pavecinc.add(cp1);
        pavecinc.add(cpinc);
        ok = catalogue.getGestionnaireBoites().isToutesLesPiecesExistante(pavecinc);
        assertFalse(ok);
    }

    @Test
    void testGestionPiecesManquantesEtEtatBoite() throws SQLException, ClassNotFoundException{
        ConnexionMySQL connexion = new ConnexionMySQL();
        connexion.connecter("localhost", "LEGO", "root", "secret");
        catalogue = new Catalogue(connexion);

        themesw = new Theme(1, "starwars", 0);
        themecw = new Theme(2, "clonewars", 1);   
        themeville = new Theme(3, "ville", 0);

        catalogue.getGestionnaireThemes().ajouterTheme(themesw);
        catalogue.getGestionnaireThemes().ajouterTheme(themecw);
        catalogue.getGestionnaireThemes().ajouterTheme(themeville);

        cat = new Categorie(1, "brique");
        rouge = new Couleur(1, "rouge", "ff0000", false);
        bleu = new Couleur(2, "bleu", "0000ff", false);
        piece1 = new Piece("p1", "brique2x4", cat);
        piece2 = new Piece("p2", "brique2x2", cat);

        cp1 = new ContenuPiece(false, 2, piece1, rouge);
        cp2 = new ContenuPiece(false, 4, piece2, bleu);

        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp1);
        catalogue.getGestionnaireBoites().ajouterContenuPiece(cp2);
        catalogue.getGestionnaireBoites().ajouterPiece(piece1);
        catalogue.getGestionnaireBoites().ajouterPiece(piece2);
        catalogue.getGestionnaireBoites().ajouterCouleur(rouge);
        catalogue.getGestionnaireBoites().ajouterCouleur(bleu);

        Set<ContenuPiece> pb1 = new HashSet<ContenuPiece>();
        pb1.add(cp1);
        Contenu cont1 = new Contenu(1, 1, pb1, new HashMap<>(), new HashMap<>(), null, null);
        boite1 = new Boite("sw1", "starwars1", 2020, 1, themesw, cont1);
        cont1.setBoiteRattache(boite1);

        Set<ContenuPiece> pb2 = new HashSet<ContenuPiece>();
        pb2.add(cp1);
        pb2.add(cp2);
        Contenu cont2 = new Contenu(2, 1, pb2, new HashMap<>(), new HashMap<>(), null, null);
        boite2 = new Boite("sw2", "clonewars1", 2020, 2, themecw, cont2);
        cont2.setBoiteRattache(boite2);

        Set<ContenuPiece> pb3 = new HashSet<ContenuPiece>();
        pb3.add(cp2);
        Contenu cont3 = new Contenu(3, 1, pb3, new HashMap<>(), new HashMap<>(), null, null);
        boite3 = new Boite("vil1", "ville1", 2020, 3, themeville, cont3);
        cont3.setBoiteRattache(boite3);

        catalogue.getGestionnaireBoites().ajouterBoite(boite1);
        catalogue.getGestionnaireBoites().ajouterBoite(boite2);
        catalogue.getGestionnaireBoites().ajouterBoite(boite3);

        List<ContenuPiece> poss = new ArrayList<ContenuPiece>();
        poss.add(cp1);

        List<ContenuPiece> manq = catalogue.getPiecesManquantes(poss, boite2);
        assertTrue(manq.contains(cp2));
        assertFalse(manq.contains(cp1));

        poss = new ArrayList<ContenuPiece>();
        poss.add(cp1);
        poss.add(cp2);
        assertTrue(catalogue.estComplete(poss, boite2));

        poss = new ArrayList<ContenuPiece>();
        poss.add(cp1);
        assertFalse(catalogue.estComplete(poss, boite2));
    }
}
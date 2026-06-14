package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.List;

import fr.univorleans.iut45.briquiuto.metier.*;
import fr.univorleans.iut45.briquiuto.exception.*;

import java.time.Year;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.sql.*;
import java.util.Set;
import java.util.Map;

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
    
    public void setGestionnaireThemes(GestionnaireTheme gt) {
    this.gthemes = gt;
    }
    public void setGestionnaireBoites(GestionnaireBoite gb) {
    this.gboites = gb;
    }

    public GestionnaireTheme getGestionnaireThemes() {
        return this.gthemes;
    }


    public GestionnaireBoite getGestionnaireBoites() {
        return this.gboites;
    }

    public List<Boite> rechercheBoiteParTheme(Theme theme){
        return this.gboites.getBoitesByTheme(theme);
    }

    public List<ContenuPiece> getPiecesManquantes(List<ContenuPiece> piecesPossedes, Boite boite){
        Set<ContenuPiece> lesPiecesNecessaires = boite.getContenu().getContenuPieces();
        List<ContenuPiece> piecesManquantes = new ArrayList<>();
        for (ContenuPiece piece : lesPiecesNecessaires){
            if (!piecesPossedes.contains(piece)){
                piecesManquantes.add(piece);
            }
        }
        return piecesManquantes;
    }
    public boolean estComplete(List<ContenuPiece> piecesPossedes, Boite boite){
        return piecesPossedes.containsAll(boite.getContenu().getContenuPieces());
    }

    public List<Boite> rechercherBoitesParTheme(Theme themePrincipal){
        List<Boite> lesBoites = new ArrayList<>();
        for (Theme theme : this.gthemes.getThemeAndSousThemes(themePrincipal)){
            lesBoites.addAll(this.gboites.getBoitesByTheme(theme));
        }
        return lesBoites;
    }
    public Set<ContenuPiece> getLesContenusPieces(Map<String, List<Integer>> lesPieces){
        Set<ContenuPiece> lesContenusPieces = new HashSet<>();
        Set<ContenuPiece> toutLesContenusPieces = this.gboites.getLesContenusPieces();
        for (Map.Entry<String, List<Integer>> entry : lesPieces.entrySet()){
            for (ContenuPiece contenuPiece : toutLesContenusPieces){
                if (contenuPiece.getPiece().getNumPiece().equals(entry.getKey()) && contenuPiece.getCouleur().getIdCoul() == entry.getValue().get(0)){
                    lesContenusPieces.add(new ContenuPiece(false, entry.getValue().get(1), contenuPiece.getPiece(), contenuPiece.getCouleur()));
                }
            }
        }
        return lesContenusPieces;
    }

    public void ajoutFigurine(String idBoite, String idFig) throws SQLException{
        PreparedStatement psObtenirNumCont = laConnexion.prepareStatement("SELECT idcont FROM CONTENU WHERE numboite=?");
        psObtenirNumCont.setString(1, idBoite);
        ResultSet rsObtenirNumCont = psObtenirNumCont.executeQuery();
        rsObtenirNumCont.next();
        PreparedStatement psGetFigurineExistante = laConnexion.prepareStatement("SELECT quantitef FROM CONTENIRF WHERE idfig=? AND idcont = ?");
        psGetFigurineExistante.setString(1, idFig);
        psGetFigurineExistante.setInt(2, rsObtenirNumCont.getInt("idcont"));
        ResultSet rsGetFigurineExistante = psGetFigurineExistante.executeQuery();
        int quantiteFigurine = 1;
        PreparedStatement ps;
        if (rsGetFigurineExistante.next()){
            quantiteFigurine += rsGetFigurineExistante.getInt("quantitef");
            ps = laConnexion.prepareStatement("UPDATE CONTENIRF SET quantitef = ? WHERE idfig = ? AND idcont = ?");
            ps.setInt(1,quantiteFigurine);
            ps.setString(2, idFig);
            ps.setInt(3, rsObtenirNumCont.getInt("idcont"));
        }
        else{
            ps = laConnexion.prepareStatement("INSERT INTO CONTENIRF(idcont, idfig, quantitef) VALUES(?, ?, ?)");
            ps.setInt(1, rsObtenirNumCont.getInt("idcont"));
            ps.setString(2, idFig);
            ps.setInt(3, quantiteFigurine);
        }
        
        ps.executeUpdate();
        PreparedStatement psGetNomFigEtNbParties = laConnexion.prepareStatement("SELECT nomfig, nbparties FROM FIGURINE WHERE idfig=?");
        psGetNomFigEtNbParties.setString(1, idFig);
        ResultSet rsGetNomFigEtNbParties = psGetNomFigEtNbParties.executeQuery();
        rsGetNomFigEtNbParties.next();
        this.gboites.getBoiteByNum(idBoite).getContenu().ajouterFigurine(new Figurine(idFig, rsGetNomFigEtNbParties.getString("nomfig"), rsGetNomFigEtNbParties.getInt("nbparties")), quantiteFigurine);
    }

    public void ajoutPiece(String idBoite, String idPiece, int idCoul) throws SQLException{
        PreparedStatement psObtenirNumCont = laConnexion.prepareStatement("SELECT idcont FROM CONTENU WHERE numboite=?");
        psObtenirNumCont.setString(1, idBoite);
        ResultSet rsObtenirNumCont = psObtenirNumCont.executeQuery();
        rsObtenirNumCont.next();
        PreparedStatement psGetPieceExistante = laConnexion.prepareStatement("SELECT quantitep FROM CONTENIRP WHERE numpiece=? AND idcont = ? AND idcoul = ?");
        psGetPieceExistante.setString(1, idPiece);
        psGetPieceExistante.setInt(2, rsObtenirNumCont.getInt("idcont"));
        psGetPieceExistante.setInt(3, idCoul);
        ResultSet rsGetPieceExistante = psGetPieceExistante.executeQuery();
        int quantitePiece = 1;
        PreparedStatement ps;
        if (rsGetPieceExistante.next()){
            quantitePiece += rsGetPieceExistante.getInt("quantitep");
            ps = laConnexion.prepareStatement("UPDATE CONTENIRP SET quantitep = ? WHERE numpiece = ? AND idcont = ? AND idcoul = ?");
            ps.setInt(1,quantitePiece);
            ps.setString(2, idPiece);
            ps.setInt(3, rsObtenirNumCont.getInt("idcont"));
            ps.setInt(4, idCoul);
        }
        else{
            ps = laConnexion.prepareStatement("INSERT INTO CONTENIRP(idcont, numpiece, idcoul, en_supplement, quantitep) VALUES(?, ?, ?, 'F', ?)");
            ps.setInt(1, rsObtenirNumCont.getInt("idcont"));
            ps.setString(2, idPiece);
            ps.setInt(3, idCoul);
            ps.setInt(4, quantitePiece);
        }
        PreparedStatement getNomPieceEtCategorie = laConnexion.prepareStatement("SELECT nompiece, idcat FROM PIECE WHERE numpiece=?");
        getNomPieceEtCategorie.setString(1, idPiece);
        ResultSet rsNomPieceEtCategorie = getNomPieceEtCategorie.executeQuery();
        rsNomPieceEtCategorie.next();
        ps.executeUpdate();
        Categorie laCategorie = null;
        for (Categorie categorie : this.gboites.getLesCategories()){
            if (categorie.getIdCat() == rsNomPieceEtCategorie.getInt("idcat")){
                laCategorie = categorie;
            }
        }
        Couleur laCouleur = null;
        for (Couleur couleur : this.gboites.getLesCouleurs()){
            if (couleur.getIdCoul() == idCoul){
                laCouleur = couleur;
            }
        }
        
        this.gboites.getBoiteByNum(idBoite).getContenu().ajouterPiece(new Piece(idPiece, rsNomPieceEtCategorie.getString("nompiece"), laCategorie), quantitePiece, laCouleur);
        
    }

    public void ajoutSousBoite(String idBoite, String idBoiteAAjouter) throws SQLException{
        PreparedStatement psObtenirNumCont = laConnexion.prepareStatement("SELECT idcont FROM CONTENU WHERE numboite=?");
        psObtenirNumCont.setString(1, idBoite);
        ResultSet rsObtenirNumCont = psObtenirNumCont.executeQuery();
        rsObtenirNumCont.next();
        PreparedStatement psGetBoiteExistante = laConnexion.prepareStatement("SELECT quantiteb FROM CONTENIRB WHERE numboite=? AND idcont = ?");
        psGetBoiteExistante.setString(1, idBoiteAAjouter);
        psGetBoiteExistante.setInt(2, rsObtenirNumCont.getInt("idcont"));
        ResultSet rsGetBoiteExistante = psGetBoiteExistante.executeQuery();
        int quantiteBoite = 1;
        PreparedStatement ps;
        if (rsGetBoiteExistante.next()){
            quantiteBoite += rsGetBoiteExistante.getInt("quantiteb");
            ps = laConnexion.prepareStatement("UPDATE CONTENIRB SET quantiteb = ? WHERE numboite = ? AND idcont = ?");
            ps.setInt(1,quantiteBoite);
            ps.setString(2, idBoiteAAjouter);
            ps.setInt(3, rsObtenirNumCont.getInt("idcont"));
        }
        else{
            ps = laConnexion.prepareStatement("INSERT INTO CONTENIRB(idcont, numboite, quantiteb) VALUES(?, ?, ?)");
            ps.setInt(1, rsObtenirNumCont.getInt("idcont"));
            ps.setString(2, idBoiteAAjouter);
            ps.setInt(3, quantiteBoite);
        }
        
        ps.executeUpdate();
        this.gboites.getBoiteByNum(idBoite).getContenu().ajouterBoite(this.gboites.getBoiteByNum(idBoiteAAjouter), 1);
        
    
    }


    public void composerBoitePersonnalise(String nom, Set<ContenuPiece> pieces) throws SQLException, ExceptionBoiteDejaExistante, ExceptionPiecePasCharger{
        if (!gboites.isToutesLesPiecesExistante(pieces)){
        throw new ExceptionPiecePasCharger();
        }
        if (!gboites.getBoiteByNom(nom).isEmpty()){
            throw new ExceptionBoiteDejaExistante();
        }
        String numBoite = "PERSO-" + gboites.getAllBoites().size();
        Contenu contenu = new Contenu(0, 1, new HashSet<>(pieces), new HashMap<>(), new HashMap<>(), null, null);
        BoitePersonnalisee nouv = new BoitePersonnalisee(numBoite, nom, Year.now().getValue(), pieces.size(), null, contenu);
        contenu.setBoiteRattache(nouv);
        this.gboites.ajouterBoite(nouv);
        if (laConnexion == null) return;
        if (laConnexion == null) return;
        String numBoite = "";
        boolean existe = true;
        while (existe){
            numBoite = java.util.UUID.randomUUID().toString().substring(0, 8) + "-1";
            PreparedStatement ps = laConnexion.prepareStatement("SELECT COUNT(*) FROM BOITE WHERE numboite = ?");
            ps.setString(1, numBoite);
            ResultSet rs = ps.executeQuery();
            rs.next();
            existe = rs.getInt(1) > 0;
        }
        PreparedStatement psMaxNumContenu = laConnexion.prepareStatement("SELECT MAX(idcont) as numMax FROM CONTENU");
        ResultSet rsMaxNumContenu = psMaxNumContenu.executeQuery();
        PreparedStatement psNomExistant = laConnexion.prepareStatement("SELECT nomboite FROM BOITE");
        ResultSet rsNomExistant = psNomExistant.executeQuery();
        boolean nomExistant = false;
        while (rsNomExistant.next()){
            if (rsNomExistant.getString("nomboite").equals(nom)){
                nomExistant = true;
            }
        }
        if (!gboites.isToutesLesPiecesExistante(pieces)){
            throw new ExceptionPiecePasCharger();
        }
        if (!nomExistant){
            Set<ContenuPiece> lesPieces = new HashSet<>(pieces);
            rsMaxNumContenu.next();
            Contenu contenu = new Contenu(rsMaxNumContenu.getInt("numMax")+1, 1, lesPieces, null, null, null, null);
            BoitePersonnalisee nouv = new BoitePersonnalisee(numBoite, nom, Year.now().getValue(), pieces.size(), null, contenu);
            contenu.setBoiteRattache(nouv);
            this.gboites.ajouterBoite(nouv);
            PreparedStatement psAjoutBoite = laConnexion.prepareStatement("INSERT INTO BOITE (numboite, nomboite, annee, nbpieces, idtheme) VALUES(?, ?, ?, ?, ?)");
            psAjoutBoite.setString(1, nouv.getNumBoite());
            psAjoutBoite.setString(2, nouv.getNomBoite());
            psAjoutBoite.setInt(3, nouv.getAnnee());
            psAjoutBoite.setInt(4, nouv.getNbPieces());
            psAjoutBoite.setNull(5, java.sql.Types.INTEGER);
            psAjoutBoite.executeUpdate();
            PreparedStatement psAjoutContenu = laConnexion.prepareStatement("INSERT INTO CONTENU (idcont, version, numboite, idfig) VALUES(?, ?, ?, ?)");
            psAjoutContenu.setInt(1, contenu.getIdCont());
            psAjoutContenu.setInt(2, contenu.getVersion());
            psAjoutContenu.setString(3, nouv.getNumBoite());
            psAjoutContenu.setNull(4, java.sql.Types.VARCHAR);
            psAjoutContenu.executeUpdate();
            PreparedStatement psAjoutPiece = laConnexion.prepareStatement("INSERT INTO CONTENIRP (idcont, numpiece, idcoul, en_supplement, quantitep) VALUES(?, ?, ?, ?, ?)");
            
            for (ContenuPiece piece : pieces){
                psAjoutPiece.setInt(1, contenu.getIdCont());
                psAjoutPiece.setString(2, piece.getPiece().getNumPiece());
                psAjoutPiece.setInt(3, piece.getCouleur().getIdCoul());
                if (piece.isEnSupplement()){
                    psAjoutPiece.setString(4, "T");
                }
                else{
                    psAjoutPiece.setString(4, "F");
                }
                psAjoutPiece.setInt(5, piece.getQuantitePiece());
                psAjoutPiece.executeUpdate();
            }

        }
        else{
            throw new ExceptionBoiteDejaExistante();
        }
    }

    public void ajouterNouvelleBoite(String numBoite, String nomBoite, int annee, int idTheme) throws SQLException{
        PreparedStatement ps = this.laConnexion.prepareStatement("INSERT INTO BOITE (numboite, nomboite, annee, nbpieces, idtheme) VALUES(?, ?, ?, 0, ?)");
        ps.setString(1, numBoite);
        ps.setString(2, nomBoite);
        ps.setInt(3, annee);
        ps.setInt(4, idTheme);
        ps.executeUpdate();
        PreparedStatement psMaxNumContenu = laConnexion.prepareStatement("SELECT MAX(idcont) as numMax FROM CONTENU");
        ResultSet rsMaxNumContenu = psMaxNumContenu.executeQuery();
        rsMaxNumContenu.next();
        ps = this.laConnexion.prepareStatement("INSERT INTO CONTENU (idcont, version, numboite, idfig) VALUES(?, 1, ?, NULL)");
        ps.setInt(1,rsMaxNumContenu.getInt("numMax")+1);
        ps.setString(2, numBoite);
        ps.executeUpdate();
        Contenu contenu = new Contenu(rsMaxNumContenu.getInt("numMax")+1, 1, new HashSet<>(), new HashMap<>(), new HashMap<>(), null, null);
        Boite boite = new Boite(numBoite, nomBoite, annee, 0, this.gthemes.getTheme(idTheme), contenu);
        contenu.setBoiteRattache(boite);
        this.gboites.ajouterBoite(boite);

    }

    public void ajouterNouvellePieceEtCategorie(String nomPiece, int idCat) throws SQLException{
        PreparedStatement psMaxNumPiece = laConnexion.prepareStatement("SELECT MAX(numpiece) as numMax FROM PIECE");
        ResultSet rsMaxNumPiece = psMaxNumPiece.executeQuery();
        rsMaxNumPiece.next();
        PreparedStatement ps = laConnexion.prepareStatement("INSERT INTO PIECE (numpiece, nompiece, idcat) VALUES(?, ?, ?)");
        ps.setInt(1,rsMaxNumPiece.getInt("numMax")+1);
        ps.setString(2, nomPiece);
        ps.setInt(3, idCat);
        ps.executeUpdate();
        this.gboites.ajouterPiece(new Piece(nomPiece, nomPiece, this.gboites.getCategorie(idCat)));

    }

    public void ajouterTheme(String nomTheme, int idThemePere) throws SQLException{
        PreparedStatement psMaxNumTheme = laConnexion.prepareStatement("SELECT MAX(idTheme) as numMax FROM THEME");
        ResultSet rsMaxNumTheme = psMaxNumTheme.executeQuery();
        rsMaxNumTheme.next();
        PreparedStatement ps = laConnexion.prepareStatement("INSERT INTO THEME (idtheme, nomtheme, idtheme_pere) VALUES(?, ?, ?)");
        ps.setInt(1, rsMaxNumTheme.getInt("numMax")+1);
        ps.setString(2, nomTheme);
        ps.setInt(3, idThemePere);
        this.gthemes.ajouterTheme(new Theme(rsMaxNumTheme.getInt("numMax")+1, nomTheme, idThemePere));
    }

    public void chargerBoiteParTheme(String nomTheme) throws SQLException{
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM BOITE B JOIN THEME T ON B.idtheme = T.idtheme "+
            "WHERE T.nomtheme = ?");
        ps.setString(1, nomTheme);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }
    public void chargerBoiteParPiece(String numPiece, int idCoul) throws SQLException{
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM BOITE B "+
            "JOIN THEME T ON B.idtheme = T.idtheme "+
            "JOIN CONTENU CO ON CO.numboite = B.numboite "+
            "JOIN CONTENIRP CP ON CP.idcont = CO.idcont "+
            "WHERE CP.numpiece = ? AND CP.idcoul = ?");
        ps.setString(1, numPiece);
        ps.setInt(2, idCoul);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }
    public void chargerBoiteParPiece(String idPiece) throws SQLException{
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM BOITE B "+
            "JOIN THEME T ON B.idtheme = T.idtheme "+
            "JOIN CONTENU CO ON CO.numboite = B.numboite "+
            "JOIN CONTENIRP CP ON CP.idcont = CO.idcont "+
            "WHERE CP.numpiece = ?");
        ps.setString(1, idPiece);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }

    public void chargerBoite(String idBoite) throws SQLException{
        
        // pour recuperer les informations basique des boites et les informations du theme
        PreparedStatement ps = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM BOITE B JOIN THEME T ON B.idtheme = T.idtheme "+
            "WHERE B.numboite = ?");
        ps.setString(1, idBoite);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            this.construireBoite(rs);
        }
        
    }





    // methode a ne pas changer /!\
    private void construireBoite(ResultSet rs) throws SQLException{
        
        Theme theme = new Theme(rs.getInt("idtheme"), rs.getString("nomtheme"), rs.getInt("idtheme_pere"));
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
            Figurine figurine = new Figurine(rsFigurines.getString("idfig"), rsFigurines.getString("nomfig"), rsFigurines.getInt("nbparties"));
            contenu.ajouterFigurine(figurine, rsFigurines.getInt("quantitef"));
            this.gboites.ajouterFigurine(figurine);
        }

        /* 
        (sert a rien pour l'instant une boite ne peut pas avoir de figurine rattaché peut etre voir pour faire une methode pour charger une figurine directement plus tard)
         (pour recuperer les informations de la figurine rattachée au contenu)
        PreparedStatement psFigurineRattache = this.laConnexion.prepareStatement("SELECT F.idfig as idfig, F.nomfig as nomfig, F.nbparties as nbparties FROM CONTENU C JOIN FIGURINE F ON C.idfig = F.idfig WHERE numboite = ?");
        psFigurineRattache.setString(1, rs.getString("numboite"));
        ResultSet rsFigurineRattache = psFigurineRattache.executeQuery();
        while (rsFigurineRattache.next()){
            Figurine figurine = new Figurine(rsFigurineRattache.getString("idfig"), rsFigurineRattache.getString("nomfig"), rsFigurineRattache.getInt("nbparties"));
            contenu.setFigurineRattache(figurine);
            this.gboites.ajouterFigurine(figurine);
        }
        */

        // pour recuperer les informations des boites contenue dans la boite
        PreparedStatement psBoites = this.laConnexion.prepareStatement("SELECT B.numboite as numboite, B.nomboite as nomboite, B.annee as annee, B.nbpieces as nbpieces, "+
            "CB.quantiteb as quantiteb, "+
            "T.idtheme as idtheme, T.nomtheme as nomtheme, T.idtheme_pere as idtheme_pere "+
            "FROM CONTENIRB CB "+
            "JOIN BOITE B ON CB.numboite = B.numboite "+
            "JOIN THEME T ON B.idtheme = T.idtheme "+
            "WHERE CB.idcont = ?");
        psBoites.setInt(1, idCont);
        ResultSet rsBoites = psBoites.executeQuery();

        while (rsBoites.next()){
            Theme themeBoiteContenu = new Theme(rsBoites.getInt("idtheme"), rsBoites.getString("nomtheme"), rsBoites.getInt("idtheme_pere"));
            Boite boiteContenu = new Boite(rsBoites.getString("numboite"), rsBoites.getString("nomboite"), rsBoites.getInt("annee"), rsBoites.getInt("nbpieces"), themeBoiteContenu,null);
            contenu.ajouterBoite(boiteContenu, rsBoites.getInt("quantiteb"));
            this.gboites.ajouterBoite(boiteContenu);
            this.gthemes.ajouterTheme(themeBoiteContenu);
        } 
        Boite boite = new Boite(rs.getString("numboite"), rs.getString("nomboite"), rs.getInt("annee"), rs.getInt("nbpieces"), theme,contenu);
        contenu.setBoiteRattache(boite);
        this.gboites.ajouterBoite(boite);
    }
    public String getContenuBoitesGestionnaireBoite(){
        return this.gboites.getAllBoites().toString();
    }


    
}

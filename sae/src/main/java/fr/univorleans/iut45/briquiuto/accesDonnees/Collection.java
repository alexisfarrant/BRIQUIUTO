package fr.univorleans.iut45.briquiuto.accesDonnees;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;

import java.util.Map;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Collection{
    private ConnexionMySQL laConnexion;
    private Boite laBoite;
    private String identifiant;
    private Catalogue monCatalogue;
    public Collection(Catalogue catalogue, String identifiantUtilisateur){
        this.monCatalogue = catalogue;
        this.identifiant = identifiantUtilisateur;
        try {
            this.laConnexion = new ConnexionMySQL();
            //this.laConnexion.connecter("localhost", "APPLILEGO", "root", "secret");
            this.laConnexion.connecter("servinfo-maria", "DBo22501394", "o22501394", "o22501394");
        } catch (Exception e) {
            System.out.println("la connexion n'a pas pu être effectuée");
        }
        
    }
    public void setBoite(Boite boite){
        this.laBoite = boite;
    }
    public Boite getBoite(){
        return this.laBoite;
    }

    public void ajouterCollection(Boite boite, int quantite) throws SQLException{
        if (quantite == 1){
            PreparedStatement ps = this.laConnexion.prepareStatement("INSERT INTO COLLECTION(idutilisateur, numboite, quantitepossedee) VALUES(?, ?, 1)");
            ps.setString(1, this.identifiant);
            ps.setString(2, boite.getNumBoite());
            ps.executeUpdate();
        }
        else{
            PreparedStatement ps = this.laConnexion.prepareStatement("UPDATE COLLECTION SET quantitepossedee = ? WHERE numboite = ? AND idutilisateur = ?");
            ps.setString(3, this.identifiant);
            ps.setString(2, boite.getNumBoite());
            ps.setInt(1, quantite);
            ps.executeUpdate();
        }
    }

    public Map<Boite, Integer> getMaCollection(){
        try{
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT idutilisateur, numboite, quantitepossedee FROM COLLECTION where idutilisateur = ?");
            ps.setString(1, this.identifiant);
            ResultSet rs = ps.executeQuery();
            Map<Boite, Integer> lesBoites = new HashMap<>();
            while (rs.next()) {
                if (monCatalogue.getGestionnaireBoites().getBoiteByNum(rs.getString("numboite")) == null){
                    try{
                        monCatalogue.chargerBoite(rs.getString("numboite"));
                    }
                    catch(Exception e){
                        System.out.println("probleme");
                    }
                }
                lesBoites.put(monCatalogue.getGestionnaireBoites().getBoiteByNum(rs.getString("numboite")), rs.getInt("quantitepossedee"));
            }
            return lesBoites;
        }
        catch(Exception e){
            return new HashMap<>();
        }

    }
    public void ajouterBoiteCollection(Boite boite){
        try{
            PreparedStatement psVerifie = this.laConnexion.prepareStatement("SELECT idutilisateur, numboite, quantitepossedee FROM COLLECTION WHERE idutilisateur=? AND numboite = ?");
            psVerifie.setString(1, this.identifiant);
            psVerifie.setString(2, boite.getNumBoite());
            ResultSet rsVerifie = psVerifie.executeQuery();
            if (rsVerifie.next()){
                PreparedStatement ps = this.laConnexion.prepareStatement("UPDATE COLLECTION SET quantitepossedee = ? WHERE idutilisateur = ? AND numboite = ?");
                ps.setInt(1, rsVerifie.getInt("quantitepossedee")+1);
                ps.setString(2, rsVerifie.getString("idutilisateur"));
                ps.setString(3, rsVerifie.getString("numboite"));
                ps.executeUpdate();
            }
            else{
                PreparedStatement ps = this.laConnexion.prepareStatement("INSERT INTO COLLECTION(idutilisateur, numboite, quantitepossedee) VALUES(?, ?, 1)");
                ps.setString(1, this.identifiant);
                ps.setString(2, boite.getNumBoite());
                ps.executeUpdate();
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
    }
    public void supprimerBoite(Boite boite) throws SQLException{
        
        PreparedStatement psVerifie = this.laConnexion.prepareStatement("SELECT quantitepossedee FROM COLLECTION WHERE idutilisateur = ? AND numboite = ?");
        psVerifie.setString(1, this.identifiant);
        psVerifie.setString(2, boite.getNumBoite());
        ResultSet rsVerifie = psVerifie.executeQuery();
        if (rsVerifie.next()){
            if (rsVerifie.getInt("quantitepossedee") > 1){
                PreparedStatement ps = this.laConnexion.prepareStatement("UPDATE COLLECTION SET quantitepossedee = ? WHERE idutilisateur = ? AND numboite = ?");
                ps.setInt(1, rsVerifie.getInt("quantitepossedee")-1);
                ps.setString(2, this.identifiant);
                ps.setString(3, boite.getNumBoite());
                ps.executeUpdate();
            }
            else{
                PreparedStatement ps = this.laConnexion.prepareStatement("DELETE FROM COLLECTION WHERE idutilisateur = ? AND numboite = ?");
                ps.setString(1, this.identifiant);
                ps.setString(2, boite.getNumBoite());
                ps.executeUpdate();
            }
        }
        
    }

    public List<TableauCollection> getTableauCollection(){
        List<TableauCollection> resultat = new ArrayList<>();
        for (Map.Entry<Boite, Integer> entree : this.getMaCollection().entrySet()){
            resultat.add(new TableauCollection(entree.getKey(), entree.getValue()));
        }
        return resultat;
    }

    public void setIdentifiant(String identifiant){
        this.identifiant = identifiant;
    }
}
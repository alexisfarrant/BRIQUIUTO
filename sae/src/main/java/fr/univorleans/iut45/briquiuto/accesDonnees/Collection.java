package fr.univorleans.iut45.briquiuto.accesDonnees;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;
import java.util.Map;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class Collection{
    private ConnexionMySQL laConnexion;
    private Boite laBoite;
    private String identifiant;
    private Catalogue monCatalogue;
    public Collection(Catalogue catalogue, ConnexionMySQL connexion, String identifiantUtilisateur){
        this.monCatalogue = catalogue;
        this.laConnexion = connexion;
        this.identifiant = identifiantUtilisateur;
    }
    public void setBoite(Boite boite){
        this.laBoite = boite;
    }
    public Boite getBoite(){
        return this.laBoite;
    }
    public Map<Boite, Integer> getMaCollection(){
        try{
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT idutilisateur, numboite, quantitepossedee FROM COLLECTION where idutilisateur = ?");
            ps.setString(1, this.identifiant);
            ResultSet rs = ps.executeQuery();
            Map<Boite, Integer> lesBoites = new HashMap<>();
            while (rs.next()) {
                lesBoites.put(monCatalogue.getGestionnaireBoites().getBoiteByNum(rs.getString("idutilisateur")), rs.getInt("quantitepossedee"));
            }
            return lesBoites;
        }
        catch(Exception e){
            return null;
        }

    }
    public void ajouterBoiteCollection(Boite boite){
        try{
            PreparedStatement psVerifie = this.laConnexion.prepareStatement("SELECT idutilisateur, numboite, quantitepossedee FROM COLLECTION WHERE idutilisateur=?");
            psVerifie.setString(1, this.identifiant);
            ResultSet rsVerifie = psVerifie.executeQuery();
            if (rsVerifie.next()){
                PreparedStatement ps = this.laConnexion.prepareStatement("UPDATE COLLECTION SET quantitepossedee = ? WHERE idutilisateur = ? AND numboite = ?");
                ps.setInt(1, rsVerifie.getInt("quantitepossedee")+1);
                ps.setString(2, rsVerifie.getString("idutilisateur"));
                ps.setString(3, rsVerifie.getString("numboite"));
                ps.executeUpdate();
            }
            else{
                PreparedStatement ps = this.laConnexion.prepareStatement("INSERT INTO COLLECTION(idutilisateur, numboite, quantepossedee) VALUES(?, ?, 1)");
                ps.setString(1, rsVerifie.getString("idutilisateur"));
                ps.setString(2, rsVerifie.getString("numboite"));
                ps.executeUpdate();
            }
        }
        catch(Exception e){

        }
        
    }
    public void supprimerBoite(Boite boite){
        try {
            PreparedStatement ps = this.laConnexion.prepareStatement("DELETE FROM COLLECTION WHERE idutilisateur = ? AND numboite = ?");
            ps.setString(1, this.identifiant);
            ps.setString(2, boite.getNumBoite());
            ps.executeUpdate();
        }
        catch (Exception e) {
            
        }
    }
}
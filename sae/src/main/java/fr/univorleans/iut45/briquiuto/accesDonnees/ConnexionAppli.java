package fr.univorleans.iut45.briquiuto.accesDonnees;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.univorleans.iut45.briquiuto.exception.ExceptionUtilisateurPasSupprimable;
import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;

public class ConnexionAppli {
    private ConnexionMySQL laConnexion;
    private String role;
    private String identifiant;
    public ConnexionAppli(){
        try {
            this.laConnexion = new ConnexionMySQL();
            //this.laConnexion.connecter("localhost", "APPLILEGO", "root", "secret");
            
            this.laConnexion.connecter("servinfo-maria", "DBo22501394", "o22501394", "o22501394");
        } catch (Exception e) {
            System.out.println("la connexion n'a pas pu être effectuée");
        }
        this.role = null;
        this.identifiant = null;
    }

    public void supprimerUtilisateur(Utilisateur utilisateur) throws SQLException, ExceptionUtilisateurPasSupprimable{
        if (!utilisateur.getIdentifiant().equals("admin")){
            PreparedStatement psCollection = this.laConnexion.prepareStatement("DELETE FROM COLLECTION WHERE idutilisateur = ?");
            psCollection.setString(1, utilisateur.getIdentifiant());
            psCollection.executeUpdate();
            PreparedStatement ps = this.laConnexion.prepareStatement("DELETE FROM UTILISATEUR WHERE identifiant = ?");
            ps.setString(1, utilisateur.getIdentifiant());
            ps.executeUpdate();
        }
        else{
            throw new ExceptionUtilisateurPasSupprimable();
        }
        
    }

    public List<Utilisateur> getAllUtilisateurs(){
        List<Utilisateur> lesUtilisateurs = new ArrayList<>();
        try {
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT identifiant, role FROM UTILISATEUR");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lesUtilisateurs.add(new Utilisateur(rs.getString("identifiant"), rs.getString("role")));
            }
        } catch (Exception e) {
            System.out.println("Erreur pour recuperer les utilisateurs");
        }
        return lesUtilisateurs;
    }

    public boolean seConnecter(String identifiant, String motDePasse){
        try{
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT role FROM UTILISATEUR WHERE identifiant = ? AND motdepasse = ?");
            ps.setString(1, identifiant);
            ps.setString(2, this.hach(motDePasse));
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                this.role = rs.getString("role");
                this.identifiant = identifiant;
                return true;
            }
            else{
                return false;
            }
        }
        catch(Exception e){
            return false;
        }
    }
    public boolean sinscrire(String identifiant, String motDePasse){
        try{
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT role FROM UTILISATEUR WHERE identifiant = ?");
            ps.setString(1, identifiant);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()){
                this.role = "utilisateur";
                this.identifiant = identifiant;
                PreparedStatement psInsert = this.laConnexion.prepareStatement("INSERT INTO UTILISATEUR(identifiant, motdepasse, role) VALUES(?, ?, 'utilisateur')");
                psInsert.setString(1, identifiant);
                psInsert.setString(2, this.hach(motDePasse));
                psInsert.executeUpdate();
                return true;
            }
            else{
                return false;
            }
        }
        catch(Exception e){
            return false;
        }
    }

    public String getIdentifiant(){
        return this.identifiant;
    }

    public void setIdentifiant(String identifiant){
        this.identifiant = identifiant;
    }

    public void setRole(String role){
        this.role = role;
    }

    public String getRole(){
        return this.role;
    }

    public String hach(String motDePasse){
        long empreinte = 0;
        for (int i = 0; i < motDePasse.length(); i++) {
            empreinte += motDePasse.charAt(i) * 1249;
        }
        return empreinte + "";
    }


    public List<Utilisateur> getTousLesUtilisateurs() {
        List<Utilisateur> liste = new ArrayList<>();
        try {
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT identifiant, role FROM UTILISATEUR");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                liste.add(new Utilisateur(rs.getString("identifiant"), rs.getString("role")));
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération des utilisateurs : " + e.getMessage());
        }
        return liste;
    }
}

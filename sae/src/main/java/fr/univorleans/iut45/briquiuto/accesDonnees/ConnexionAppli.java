package fr.univorleans.iut45.briquiuto.accesDonnees;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import fr.univorleans.iut45.briquiuto.metier.ConnexionMySQL;

public class ConnexionAppli {
    private ConnexionMySQL laConnexion;
    private String role;
    private String identifiant;
    public ConnexionAppli(ConnexionMySQL connexion){
        this.laConnexion = connexion;
        this.role = null;
        this.identifiant = null;
    }

    public boolean seConnecter(String identifiant, String motDePasse){
        try{
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT role FROM UTILISATEUR WHERE identifiant = ? AND motdepasse = ?");
            ps.setString(1, identifiant);
            ps.setString(2, motDePasse);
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
            PreparedStatement ps = this.laConnexion.prepareStatement("SELECT role FROM UTILISATEUR WHERE identifiant = ? AND motdepasse = ?");
            ps.setString(1, identifiant);
            ps.setString(2, motDePasse);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()){
                this.role = "utilisateur";
                this.identifiant = identifiant;
                PreparedStatement psInsert = this.laConnexion.prepareStatement("INSERT INTO UTILISATEUR(identifiant, motdepasse, role) VALUES(?, ?, 'utilisateur')");
                psInsert.setString(1, identifiant);
                psInsert.setString(2, motDePasse);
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
}

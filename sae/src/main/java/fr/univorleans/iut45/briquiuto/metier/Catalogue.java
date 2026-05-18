package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;
import java.sql.PreparedStatement;
import java.util.ArrayList;
public class Catalogue {

    GestionnaireTheme Gthemes;
    GestionnaireBoite Gboites;
    public Catalogue(GestionnaireTheme gt,GestionnaireBoite gb){
        this.Gthemes=gt;
        this.Gboites=gb;
    }
    
    public List<Boite> rechercheBoiteParTheme(Theme theme){
        return this.Gboites.getBoiteByTheme(theme);
    }

    public void composerBoitePersonnalise(String nom, List<Piece> pieces){
        this.Gboites
    }

    public String getResultat(String requete){
        switch case
    }
}

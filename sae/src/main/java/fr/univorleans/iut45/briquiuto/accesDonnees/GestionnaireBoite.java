package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.ArrayList;
import java.util.List;
import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.BoitePersonnalisee;
public class GestionnaireBoite {
    private List<Boite> lesBoites;
    public GestionnaireBoite(List<Boite> lesBoites){
        this.lesBoites = lesBoites;
    }
    public List<Boite> getAllBoites(){
        return this.lesBoites;
    }
    public List<Boite> getBoiteByNom(String nomBoite){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: lesBoites){
            if (boite.getNomBoite().equals(nomBoite)){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<Boite> getBoiteByNum(String numBoite){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: lesBoites){
            if (boite.getNumBoite().equals(numBoite)){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<Boite> getBoiteByYear(int annee){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: lesBoites){
            if (boite.getAnnee() == annee){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<BoitePersonnalisee> getBoitePersonnalisee(){
        List<BoitePersonnalisee> resultat = new ArrayList<>();
        for (Boite boite: lesBoites){
            if (boite instanceof BoitePersonnalisee){
                resultat.add((BoitePersonnalisee) boite);
            }
        }
        return resultat;
    }

}

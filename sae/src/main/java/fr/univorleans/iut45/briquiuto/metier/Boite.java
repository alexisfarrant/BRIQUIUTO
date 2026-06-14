package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;


public class Boite {
    private Theme theme;
    private String numBoite;
    private String nomBoite;
    private int annee;
    private int nbPieces;
    private Contenu contenu;

    private boolean complete;

    public Boite(String numBoite, String nomBoite, int annee, int nbPieces, Theme theme, Contenu contenu){
        this.theme = theme;
        this.numBoite = numBoite;
        this.nomBoite = nomBoite;
        this.annee = annee;
        this.nbPieces = nbPieces;
        this.contenu = contenu;
        complete = false;
    }
    public Theme getTheme(){
        return this.theme;
    }
    public Contenu getContenu(){
        return this.contenu;
    }
    public String getNumBoite(){
        return this.numBoite;
    }
    public String getNomBoite(){
        return this.nomBoite;
    }
    public int getAnnee(){
        return this.annee;
    }
    public int getNbPieces(){
        return this.nbPieces;
    }

    public void setContenu(Contenu contenu){
        this.contenu = contenu;
    }

    public boolean isComplete(){ return this.complete;}

    public void marquerCompleteIncomplete(){

        if (complete){
            complete = false;
        }else{
            complete = true;
        }
        
    }
    
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Boite)){return false;}
        Boite boite = (Boite) obj;
        return this.numBoite.equals(boite.numBoite);
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.numBoite);
    }
    @Override
    public String toString(){
        return "La boite " + this.nomBoite + " num: " + this.numBoite + " sortie en " + this.annee + " avec " + this.nbPieces + " pieces \ncontient:\n" + this.contenu; 
    }

}

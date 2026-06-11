
package fr.univorleans.iut45.briquiuto.metier;

import java.util.Objects;
public class Categorie{
    private int idCat;
    private String nomCat;
    public Categorie(int idCat, String nomCat){
        this.idCat = idCat;
        this.nomCat = nomCat;
    }
    public int getIdCat(){
        return this.idCat;
    }
    public String getNomCat(){
        return this.nomCat;
    }
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Categorie)){return false;}
        Categorie categorie = (Categorie) obj;
        return this.idCat == categorie.idCat;
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.idCat);
    }
    @Override
    public String toString(){
        return this.nomCat;
    }
}
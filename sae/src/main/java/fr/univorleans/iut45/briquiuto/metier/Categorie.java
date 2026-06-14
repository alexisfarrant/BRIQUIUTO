package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Catégorie d'une piece lego (ex: brique, plaque, etc).
 */
public class Categorie{
    private int idCat;
    private String nomCat;

    /**
     * @param idCat id de la catégorie
     * @param nomCat nom de la catégorie
     */
    public Categorie(int idCat, String nomCat){
        this.idCat = idCat;
        this.nomCat = nomCat;
    }

    /** @return l'id de la catégorie */
    public int getIdCat(){ return this.idCat; }

    /** @return le nom de la catégorie */
    public String getNomCat(){ return this.nomCat; }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Categorie)){return false;}
        Categorie categorie = (Categorie) obj;
        return this.idCat == categorie.idCat;
    }

    @Override
    public int hashCode(){ return Objects.hash(this.idCat); }

    @Override
    public String toString(){ return this.nomCat; }
}
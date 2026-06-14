package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;
public class Couleur{
    private int idCoul;
    private String nomCoul;
    private String rgb;
    private boolean transparent;
    public Couleur(int idCoul, String nomCoul, String rgb, boolean transparent){
        this.idCoul = idCoul;
        this.nomCoul = nomCoul;
        this.rgb = rgb;
        this.transparent = transparent;
    }
    public int getIdCoul(){
        return this.idCoul;
    }
    public String getNomCoul(){
        return this.nomCoul;
    }
    public String getRgb(){
        return this.rgb;
    }
    public boolean isTransparent(){
        return this.transparent;
    }
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Couleur)){return false;}
        Couleur couleur = (Couleur) obj;
        return this.getIdCoul() == couleur.getIdCoul();
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.idCoul);
    }
    @Override
    public String toString(){
        return this.nomCoul + " transparent : " + this.transparent;
    }
}
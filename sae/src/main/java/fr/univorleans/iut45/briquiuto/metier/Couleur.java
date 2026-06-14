package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente une couleur de piece lego.
 */
public class Couleur{
    private int idCoul;
    private String nomCoul;
    private String rgb;
    private boolean transparent;

    /**
     * @param idCoul id de la couleur
     * @param nomCoul nom de la couleur
     * @param rgb code RGB
     * @param transparent true si la piece est transparente
     */
    public Couleur(int idCoul, String nomCoul, String rgb, boolean transparent){
        this.idCoul = idCoul;
        this.nomCoul = nomCoul;
        this.rgb = rgb;
        this.transparent = transparent;
    }

    /** @return l'id de la couleur */
    public int getIdCoul(){ return this.idCoul; }

    /** @return le nom de la couleur */
    public String getNomCoul(){ return this.nomCoul; }

    /** @return le code RGB */
    public String getRgb(){ return this.rgb; }

    /** @return true si transparent */
    public boolean isTransparent(){ return this.transparent; }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Couleur)){return false;}
        Couleur couleur = (Couleur) obj;
        return this.getIdCoul() == couleur.getIdCoul();
    }

    @Override
    public int hashCode(){ return Objects.hash(this.idCoul); }

    @Override
    public String toString(){ return this.nomCoul + " transparent : " + this.transparent; }
}
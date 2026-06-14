package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente une figurine lego (minifig).
 */
public class Figurine{
    private String idFig;
    private String nomFig;
    private int nbParties;

    /**
     * @param idFig id de la figurine
     * @param nomFig nom de la figurine
     * @param nbParties nb de parties qui la composent
     */
    public Figurine(String idFig, String nomFig, int nbParties){
        this.idFig = idFig;
        this.nomFig = nomFig;
        this.nbParties = nbParties;
    }

    /** @return l'id de la figurine */
    public String getIdFig(){ return this.idFig; }

    /** @return le nom de la figurine */
    public String getNomFig(){ return this.nomFig; }

    /** @return le nb de parties */
    public int getNbParties(){ return this.nbParties; }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Figurine)){return false;}
        Figurine figurine = (Figurine) obj;
        return this.idFig.equals(figurine.idFig);
    }

    @Override
    public int hashCode(){ return Objects.hash(this.idFig); }

    @Override
    public String toString(){
        return "La figurine " + this.nomFig + "num: " + this.idFig + " a " + this.nbParties + " parties";
    }
}
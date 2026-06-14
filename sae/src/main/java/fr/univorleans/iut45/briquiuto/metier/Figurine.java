package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

public class Figurine{
    private String idFig;
    private String nomFig;
    private int nbParties;
    public Figurine(String idFig, String nomFig, int nbParties){
        this.idFig = idFig;
        this.nomFig = nomFig;
        this.nbParties = nbParties;
    }
    public String getIdFig(){
        return this.idFig;
    }
    public String getNomFig(){
        return this.nomFig;
    }
    public int getNbParties(){
        return this.nbParties;
    }
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Figurine)){return false;}
        Figurine figurine = (Figurine) obj;
        return this.idFig.equals(figurine.idFig);
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.idFig);
    }
<<<<<<< HEAD
=======
    @Override
    public String toString(){
        return "La figurine " + this.nomFig + "num: " + this.idFig + " a " + this.nbParties + " parties";
    }
>>>>>>> main
}
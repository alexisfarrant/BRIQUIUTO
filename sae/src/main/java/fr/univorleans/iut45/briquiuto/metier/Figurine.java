public class Figurine{
    private int idFig;
    private String nomFig;
    private int nbParties;
    public Figurine(int idFig, String nomFig, int nbParties){
        this.idFig = idFig;
        this.nomFig = nomFig;
        this.nbParties = nbParties;
    }
    public int getIdFig(){
        return this.idFig;
    }
    public String getNomFig(){
        return this.nomFig;
    }
    public int getNbParties(){
        return this.nbParties;
    }
}

public class Boite {
    private Theme theme;
    private String numBoite;
    private String nomBoite;
    private int annee;
    private int nbPieces;
    private Contenu contenu;
    public Boite(String numBoite, String nomBoite, int annee, int nbPieces, Theme theme, Contenu contenu){
        this.theme = theme;
        this.numBoite = numBoite;
        this.nomBoite = nomBoite;
        this.annee = annee;
        this.nbPieces = nbPieces;
        this.contenu = contenu;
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


}

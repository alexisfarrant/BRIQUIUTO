package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente une boite lego avec son contenu et son theme.
 */
public class Boite {
    private Theme theme;
    private String numBoite;
    private String nomBoite;
    private int annee;
    private int nbPieces;
    private Contenu contenu;
    private boolean complete;

    /**
     * Constructeur d'une boite.
     * @param numBoite num unique de la boite
     * @param nomBoite nom de la boite
     * @param annee année de sortie
     * @param nbPieces nb de pieces
     * @param theme le theme de la boite
     * @param contenu le contenu de la boite
     */
    public Boite(String numBoite, String nomBoite, int annee, int nbPieces, Theme theme, Contenu contenu){
        this.theme = theme;
        this.numBoite = numBoite;
        this.nomBoite = nomBoite;
        this.annee = annee;
        this.nbPieces = nbPieces;
        this.contenu = contenu;
        complete = false;
    }

    /** @return le theme de la boite */
    public Theme getTheme(){ return this.theme; }

    public String getNomTheme(){ return this.theme.getNomTheme();}

    /** @return le contenu de la boite */
    public Contenu getContenu(){ return this.contenu; }

    /** @return le num de la boite */
    public String getNumBoite(){ return this.numBoite; }

    /** @return le nom de la boite */
    public String getNomBoite(){ return this.nomBoite; }

    /** @return l'année de sortie */
    public int getAnnee(){ return this.annee; }

    public String getStrAnnee(){ 
        return this.annee+"";
    }

    /** @return le nb de pieces */
    public int getNbPieces(){ 
        if (this.contenu == null) {
            return 0;
        }
        return this.contenu.getNbPieces();
    }

    public String getNombrePieces(){ 
        if (this.contenu == null) {
            return 0+"";
        }
        return this.contenu.getNbPieces()+"";
    }

    public int getNbFigurines(){
        if (this.contenu == null) {
            return 0;
        }
        return this.contenu.getNbFigurines();
    }

    public int getNbSousBoites(){
        if (this.contenu == null) {
            return 0;
        }
        return this.contenu.getNbSousBoites();
    }

    /** @return true si la boite est complete */
    public boolean isComplete(){ return this.complete; }

    /**
     * Bascule l'état de la boite entre complete et incomplete.
     */
    public void marquerCompleteIncomplete(){
        if (this.complete){
            this.complete = false;
        }else{
            this.complete = true;
        }
    }

    public boolean contientPiece(String nomPiece){
        if (this.contenu != null){
            return this.contenu.contientPiece(nomPiece);
        }
        return false;
    }

    public void ajouterPiece(Piece piece, int quantite, Couleur couleur){
        this.contenu.ajouterPiece(piece, quantite, couleur);
        this.nbPieces += quantite;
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
    public int hashCode(){ return Objects.hash(this.numBoite); }

    @Override
    public String toString(){
        return "La boite " + this.nomBoite + " num: " + this.numBoite + " sortie en " + this.annee + " avec " + this.nbPieces + " pieces \ncontient:\n" + this.contenu;
    }
}
package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente une piece lego avec sa catégorie.
 */
public class Piece{
    private String numPiece;
    private String nomPiece;
    private Categorie categorie;

    /**
     * @param numPiece num unique de la piece
     * @param nomPiece nom de la piece
     * @param categorie catégorie de la piece
     */
    public Piece(String numPiece, String nomPiece, Categorie categorie){
        this.numPiece = numPiece;
        this.nomPiece = nomPiece;
        this.categorie = categorie;
    }

    /** @return la catégorie */
    public Categorie getCategorie(){ return this.categorie; }

    /** @return le num de la piece */
    public String getNumPiece(){ return this.numPiece; }

    /** @return le nom de la piece */
    public String getNomPiece(){ return this.nomPiece; }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Piece)){return false;}
        Piece piece = (Piece) obj;
        return this.numPiece.equals(piece.numPiece);
    }

    @Override
    public int hashCode(){ return Objects.hash(this.numPiece); }

    @Override
    public String toString(){
        return "La piece: " + this.nomPiece + " num: " + this.numPiece + " Appartient a la catégorie : " + this.categorie +"\n";
    }
}
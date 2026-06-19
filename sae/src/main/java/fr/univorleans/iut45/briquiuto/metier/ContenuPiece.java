package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente une piece dans le contenu d'une boite,
 * avec sa couleur, sa quantité et si elle est en supplement.
 */
public class ContenuPiece{
    private boolean enSupplement;
    private int quantitePiece;
    private Piece piece;
    private Couleur couleur;

    /**
     * @param enSupplement true si c'est une piece en supplement
     * @param quantitePiece nb d'exemplaires
     * @param piece la piece
     * @param couleur la couleur de la piece
     */
    public ContenuPiece(boolean enSupplement, int quantitePiece, Piece piece, Couleur couleur){
        this.enSupplement = enSupplement;
        this.quantitePiece = quantitePiece;
        this.piece = piece;
        this.couleur = couleur;
    }

    /** @return la piece */
    public Piece getPiece(){ return this.piece; }

    /** @return true si la piece est en supplement */
    public boolean isEnSupplement(){ return this.enSupplement; }

    /** @return la quantité */
    public int getQuantitePiece(){ return this.quantitePiece; }

    /** @return la couleur */
    public Couleur getCouleur(){ return this.couleur; }

    public String getNum(){
        return this.piece.getNumPiece();
    }

    public String getNomCouleur(){
        return this.couleur.getNomCoul();
    }

    public String getNom(){
        return this.piece.getNomPiece();
    }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof ContenuPiece)){return false;}
        ContenuPiece piece = (ContenuPiece) obj;
        return this.piece.equals(piece.getPiece()) && this.couleur.equals(piece.getCouleur());
    }

    @Override
    public int hashCode(){ return Objects.hash(this.getPiece().getNumPiece(),this.getCouleur().getIdCoul()); }

    @Override
    public String toString(){
        return "\n"+this.piece + " est de couleur : " + this.couleur + " en " + this.quantitePiece + " exemplaires " + " piece summplementaires : " + this.enSupplement + "\n";
    }
}
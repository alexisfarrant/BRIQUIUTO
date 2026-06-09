package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

public class ContenuPiece{
    private boolean enSupplement;
    private int quantitePiece;
    private Piece piece;
    private Couleur couleur;
    public ContenuPiece(boolean enSupplement, int quantitePiece, Piece piece, Couleur couleur){
        this.enSupplement = enSupplement;
        this.quantitePiece = quantitePiece;
        this.piece = piece;
        this.couleur = couleur;
    }
    public Piece getPiece(){
        return this.piece;
    }
    public boolean isEnSupplement(){
        return this.enSupplement;
    }
    public int getQuantitePiece(){
        return this.quantitePiece;
    }
    public Couleur getCouleur(){
        return this.couleur;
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
    public int hashCode(){
        return Objects.hash(this.getPiece().getNumPiece(),this.getCouleur().getIdCoul());
    }
    @Override
    public String toString(){
        return this.piece + " est de couleur : " + this.couleur + " en " + this.quantitePiece + " exemplaires " + " piece summplementaires : " + this.enSupplement + "\n";
    }
}
<<<<<<< HEAD
package fr.univorleans.iut45.briquiuto.metier;
=======
>>>>>>> devBilal
import java.util.Objects;
public class Piece{
    private int numPiece;
    private String nomPiece;
    private Categorie categorie;
    public Piece(int numPiece, String nomPiece, Categorie categorie){
        this.numPiece = numPiece;
        this.nomPiece = nomPiece;
        this.categorie = categorie;
    }
    public Categorie getCategorie(){
        return this.categorie;
    }
    public int getNumPiece(){
        return this.numPiece;
    }
    public String getNomPiece(){
        return this.nomPiece;
    }
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Piece)){return false;}
        Piece piece = (Piece) obj;
        return this.numPiece == piece.getNumPiece();
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.numPiece);
    }
}
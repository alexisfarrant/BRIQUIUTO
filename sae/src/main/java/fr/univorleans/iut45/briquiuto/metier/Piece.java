package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;
public class Piece{
    private String numPiece;
    private String nomPiece;
    private Categorie categorie;
    public Piece(String numPiece, String nomPiece, Categorie categorie){
        this.numPiece = numPiece;
        this.nomPiece = nomPiece;
        this.categorie = categorie;
    }
    public Categorie getCategorie(){
        return this.categorie;
    }
    public String getNumPiece(){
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
        return this.numPiece.equals(piece.numPiece);
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.numPiece);
    }
    @Override
    public String toString(){
        return "La piece: " + this.nomPiece + " num: " + this.numPiece + " Appartient a la catégorie : " + this.categorie +"\n";
    }
}
public class Piece{
    private int numPiece;
    private String nomPiece;
    private Couleur couleur;
    private Categorie categorie;
    public Piece(int numPiece, String nomPiece, Couleur couleur, Categorie categorie){
        this.numPiece = numPiece;
        this.nomPiece = nomPiece;
        this.couleur = couleur;
        this.categorie = categorie;
    }
    public Categorie getCategorie(){
        return this.categorie;
    }
    public Couleur getCouleur(){
        return this.couleur;
    }
    public int getNumPiece(){
        return this.numPiece;
    }
    public String getNomPiece(){
        return this.nomPiece;
    }
}
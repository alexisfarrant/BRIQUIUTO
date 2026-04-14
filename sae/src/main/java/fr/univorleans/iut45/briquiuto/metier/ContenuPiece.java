public class ContenuPiece{
    private boolean enSupplement;
    private int quantitePiece;
    private Piece piece;
    public ContenuPiece(boolean enSupplement, int quantitePiece, Piece piece){
        this.enSupplement = enSupplement;
        this.quantitePiece = quantitePiece;
        this.piece = piece;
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
}
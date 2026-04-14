import java.util.ArrayList;
import java.util.List;

public class Contenu{
    private int idCont;
    private int version;
    private List<ContenuPiece> lesPieces;
    private List<Figurine> lesFigurines;
    public Contenu(int idCont, int version, List<ContenuPiece> lesPieces, List<Figurine> lesFigurines){
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
    }
    public List<Figurine> getFigurines(){
        return this.lesFigurines;
    }
    public List<ContenuPiece> getPieces(){
        return this.lesPieces;
    }
    public int getIdCont(){
        return this.idCont;
    }
    public int getVersion(){
        return this.version;
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Contenu{
    private int idCont;
    private int version;
    private Set<ContenuPiece> lesPieces;
    private List<Figurine> lesFigurines; // faire une map
    private List<Boite> boites; // faire une map
    private Figurine figurineRattachement;
    private Boite boiteRattachement; //soit une boite soit une figurine
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, List<Figurine> lesFigurines, Figurine figurine, List<Boite> boites){
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
        this.figurine = figurine;
        this.boites = boites;
    }
    public List<Figurine> getFigurines(){
        return this.lesFigurines;
    }
    public Set<ContenuPiece> getPieces(){
        return this.lesPieces;
    }
    public int getIdCont(){
        return this.idCont;
    }
    public int getVersion(){
        return this.version;
    }
    public Figurine getFigurine(){
        return this.figurine;
    }
    public List<Boite> getBoites(){
        return this.boites;
    }
}
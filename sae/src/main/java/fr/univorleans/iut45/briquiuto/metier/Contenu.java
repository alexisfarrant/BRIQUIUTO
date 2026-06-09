<<<<<<< HEAD
package fr.univorleans.iut45.briquiuto.metier;

import java.util.HashMap;
import java.util.Objects;
=======
import java.util.ArrayList;
import java.util.List;
>>>>>>> devBilal
import java.util.Set;

public class Contenu{
    private int idCont;
    private int version;
    private Set<ContenuPiece> lesPieces;
<<<<<<< HEAD
    private HashMap<Figurine, Integer> lesFigurines;
    private HashMap<Boite, Integer> boites;
    private Figurine figurineRattachement;
    private Boite boiteRattachement; //soit une boite soit une figurine
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, HashMap<Figurine, Integer> lesFigurines, HashMap<Boite, Integer> boites, Figurine figurineRattachement, Boite boiteRattachement){
=======
    private List<Figurine> lesFigurines;
    private List<Boite> boites;
    private Figurine figurine;
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, List<Figurine> lesFigurines, Figurine figurine, List<Boite> boites){
>>>>>>> devBilal
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
<<<<<<< HEAD
        this.figurineRattachement = figurineRattachement;
        this.boiteRattachement = boiteRattachement;
        this.boites = boites;
    }
    public HashMap<Figurine, Integer> getFigurines(){
=======
        this.figurine = figurine;
        this.boites = boites;
    }
    public List<Figurine> getFigurines(){
>>>>>>> devBilal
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
<<<<<<< HEAD
    public Figurine getFigurineRattachement(){
        return this.figurineRattachement;
    }
    public HashMap<Boite, Integer> getBoites(){
        return this.boites;
    }
    public Boite getBoiteRattachement(){
        return this.boiteRattachement;
    }
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Contenu)){return false;}
        Contenu contenu = (Contenu) obj;
        return this.idCont == contenu.idCont;
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.idCont);
    }
=======
    public Figurine getFigurine(){
        return this.figurine;
    }
    public List<Boite> getBoites(){
        return this.boites;
    }
>>>>>>> devBilal
}
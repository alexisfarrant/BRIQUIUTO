package fr.univorleans.iut45.briquiuto.metier;

import java.util.Map;
import java.util.Objects;
<<<<<<< HEAD
import java.util.ArrayList;
import java.util.List;
=======
>>>>>>> main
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
    private List<Figurine> lesFigurines;
    private List<Boite> boites;
    private Figurine figurine;
    }
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, List<Figurine> lesFigurines, Figurine figurine, List<Boite> boites){
=======
    private Map<Figurine, Integer> lesFigurines;
    private Map<Boite, Integer> boites;
    private Figurine figurineRattachement;
    private Boite boiteRattachement; //soit une boite soit une figurine
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, Map<Figurine, Integer> lesFigurines, Map<Boite, Integer> boites, Figurine figurineRattachement, Boite boiteRattachement){
>>>>>>> main
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
        this.figurineRattachement = figurineRattachement;
        this.boiteRattachement = boiteRattachement;
        this.boites = boites;
    }
<<<<<<< HEAD
    public HashMap<Figurine, Integer> getFigurines(){
        this.figurine = figurine;
        this.boites = boites;
    }
    public List<Figurine> getFigurines(){
=======
    public Map<Figurine, Integer> getFigurines(){
>>>>>>> main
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
    public Figurine getFigurineRattachement(){
        return this.figurineRattachement;
    }
    public Map<Boite, Integer> getBoites(){
        return this.boites;
    }
    public Boite getBoiteRattachement(){
        return this.boiteRattachement;
    }
    public Set<ContenuPiece> getContenuPieces(){
        return this.lesPieces;
    }
    public void ajouterFigurine(Figurine figurine, int quantite){
        this.lesFigurines.put(figurine, quantite);
    }
    public void ajouterBoite(Boite boite, int quantite){
        this.boites.put(boite, quantite);
    }
    public void setFigurineRattache(Figurine figurine){
        this.figurineRattachement = figurine;
    }
    public void setBoiteRattache(Boite boite){
        this.boiteRattachement = boite;
    }
    public void ajouterPiece(Piece piece, int quantite){
        ContenuPiece contenuPiece = new ContenuPiece(false, quantite, piece, null);
        this.lesPieces.add(contenuPiece);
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
<<<<<<< HEAD
    public Figurine getFigurine(){
        return this.figurine;
    }
    public List<Boite> getBoites(){
        return this.boites;
    }
=======
    @Override
    public String toString(){
        return "le contenu num: " + this.idCont + " en version " + this.version + " avec cette boite rattaché: " + this.boiteRattachement.getNumBoite() + " et cette figurine: " + this.figurineRattachement + "\nles pieces:\n" + this.lesPieces + " les figurines: " + this.lesFigurines + " et contient ces boites: " + this.boites + "\n";
    }
>>>>>>> main
}
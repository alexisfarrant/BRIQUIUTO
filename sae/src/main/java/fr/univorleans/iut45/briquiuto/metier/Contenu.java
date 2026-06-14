package fr.univorleans.iut45.briquiuto.metier;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class Contenu{
    private int idCont;
    private int version;
    private Set<ContenuPiece> lesPieces;
    private Map<Figurine, Integer> lesFigurines;
    private Map<Boite, Integer> boites;
    private Figurine figurineRattachement;
    private Boite boiteRattachement; //soit une boite soit une figurine
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, Map<Figurine, Integer> lesFigurines, Map<Boite, Integer> boites, Figurine figurineRattachement, Boite boiteRattachement){
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
        this.figurineRattachement = figurineRattachement;
        this.boiteRattachement = boiteRattachement;
        this.boites = boites;
    }
    public Map<Figurine, Integer> getFigurines(){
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

    public void retirerPiece(Piece piece, int quantite){
        for (ContenuPiece contenuPiece : this.lesPieces) {
            if (contenuPiece.getPiece().equals(piece)) {
                int nouvelleQuantite = contenuPiece.getQuantitePiece() - quantite;
                if (nouvelleQuantite <= 0) {
                    this.lesPieces.remove(contenuPiece);
                } else {
                    this.lesPieces.remove(contenuPiece);
                    ContenuPiece nouveauContenuPiece = new ContenuPiece(contenuPiece.isEnSupplement(), nouvelleQuantite, piece, contenuPiece.getCouleur());
                    this.lesPieces.add(nouveauContenuPiece);
                }
                break;
            }
        }
    }

    public void retirerFigurine(Figurine figurine, int quantite){
        if (this.lesFigurines.containsKey(figurine)) {
            int nouvelleQuantite = this.lesFigurines.get(figurine) - quantite;
            if (nouvelleQuantite <= 0) {
                this.lesFigurines.remove(figurine);
            } else {
                this.lesFigurines.put(figurine, nouvelleQuantite);
            }
        }
    }

    public void retirerBoite(Boite boite, int quantite){
        if (this.boites.containsKey(boite)) {
            int nouvelleQuantite = this.boites.get(boite) - quantite;
            if (nouvelleQuantite <= 0) {
                this.boites.remove(boite);
            } else {
                this.boites.put(boite, nouvelleQuantite);
            }
        }
    }

    public void ajouterPiece(Piece piece, int quantite, Couleur couleur){
        ContenuPiece contenuPiece = new ContenuPiece(false, quantite, piece, couleur);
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
    @Override
    public String toString(){
        return "le contenu num: " + this.idCont + " en version " + this.version + " avec cette boite rattaché: " + this.boiteRattachement.getNumBoite() + " et cette figurine: " + this.figurineRattachement + "\nles pieces:\n" + this.lesPieces + " les figurines: " + this.lesFigurines + " et contient ces boites: " + this.boites + "\n";
    }
}
package fr.univorleans.iut45.briquiuto.metier;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.checkerframework.common.returnsreceiver.qual.This;

/**
 * Represente le contenu d'une boite lego :
 * les pieces, figurines et sous-boites qu'elle contient.
 */
public class Contenu{
    private int idCont;
    private int version;
    private Set<ContenuPiece> lesPieces;
    private Map<Figurine, Integer> lesFigurines;
    private Map<Boite, Integer> boites;
    private Figurine figurineRattachement;
    private Boite boiteRattachement;

    /**
     * @param idCont id du contenu
     * @param version version du contenu
     * @param lesPieces les pieces contenues
     * @param lesFigurines les figurines avec leur quantité
     * @param boites les sous-boites avec leur quantité
     * @param figurineRattachement figurine rattachée au contenu (peut etre null)
     * @param boiteRattachement boite à laquelle appartient ce contenu
     */
    public Contenu(int idCont, int version, Set<ContenuPiece> lesPieces, Map<Figurine, Integer> lesFigurines, Map<Boite, Integer> boites, Figurine figurineRattachement, Boite boiteRattachement){
        this.idCont = idCont;
        this.version = version;
        this.lesPieces = lesPieces;
        this.lesFigurines = lesFigurines;
        this.figurineRattachement = figurineRattachement;
        this.boiteRattachement = boiteRattachement;
        this.boites = boites;
    }

    public int getNbPieces(){
        int total = 0;
        for (ContenuPiece contenuPiece : this.lesPieces){
            total += contenuPiece.getQuantitePiece();
        }
        return total;
    }

    public int getNbFigurines(){
        int total = 0;
        for (Map.Entry<Figurine, Integer> entree : this.lesFigurines.entrySet()){
            total += entree.getValue();
        }
        return total;
    }

    public int getNbSousBoites(){
        int total = 0;
        for (Map.Entry<Boite, Integer> entree : this.boites.entrySet()){
            total += entree.getValue();
        }
        return total;
    }

    /** @return map figurine -> quantité */
    public Map<Figurine, Integer> getFigurines(){ return this.lesFigurines; }

    /** @return les pieces du contenu */
    public Set<ContenuPiece> getPieces(){ return this.lesPieces; }

    /** @return id du contenu */
    public int getIdCont(){ return this.idCont; }

    /** @return version du contenu */
    public int getVersion(){ return this.version; }

    /** @return la figurine rattachée (peut etre null) */
    public Figurine getFigurineRattachement(){ return this.figurineRattachement; }

    /** @return map boite -> quantité pour les sous-boites */
    public Map<Boite, Integer> getBoites(){ return this.boites; }

    /** @return la boite à laquelle appartient ce contenu */
    public Boite getBoiteRattachement(){ return this.boiteRattachement; }

    /** @return les pieces (alias de getPieces) */
    public Set<ContenuPiece> getContenuPieces(){ return this.lesPieces; }

    /**
     * Ajoute ou met à jour une figurine dans le contenu.
     * @param figurine la figurine
     * @param quantite sa quantité
     */
    public void ajouterFigurine(Figurine figurine, int quantite){
        this.lesFigurines.put(figurine, quantite);
    }

    /**
     * Ajoute une sous-boite au contenu.
     * @param boite la boite à ajouter
     * @param quantite sa quantité
     */
    public void ajouterBoite(Boite boite, int quantite){
        this.boites.put(boite, quantite);
    }

    /** @param figurine la figurine à rattacher au contenu */
    public void setFigurineRattache(Figurine figurine){ this.figurineRattachement = figurine; }

    /** @param boite la boite à rattacher au contenu */
    public void setBoiteRattache(Boite boite){ this.boiteRattachement = boite; }

    /**
     * Ajoute une piece au contenu sans couleur (usage interne).
     * @param piece la piece
     * @param quantite sa quantité
     */
    public void ajouterPiece(Piece piece, int quantite){
        ContenuPiece contenuPiece = new ContenuPiece(false, quantite, piece, null);
        this.lesPieces.add(contenuPiece);
    }

    public boolean contientPiece(String nomPiece){
        for (ContenuPiece contenuPiece : this.lesPieces){
            if (contenuPiece.getPiece().getNomPiece().equals(nomPiece)){
                return true;
            }
        }
        return false;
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
    public int hashCode(){ return Objects.hash(this.idCont); }

    @Override
    public String toString(){
        return "le contenu num: " + this.idCont + " en version " + this.version + " avec cette boite rattaché: " + this.boiteRattachement.getNumBoite() + " et cette figurine: " + this.figurineRattachement + "\nles pieces:\n" + this.lesPieces + " les figurines: " + this.lesFigurines + " et contient ces boites: " + this.boites + "\n";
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
        ContenuPiece cible = new ContenuPiece(false, quantite, piece, couleur);
        ContenuPiece existant = null;
        for (ContenuPiece contenuPiece : this.lesPieces) {
            if (contenuPiece.equals(cible)) {
                existant = contenuPiece;
                break;
            }
        }
        if (existant != null) {
            int nouvelleQuantite = existant.getQuantitePiece() + quantite;
            this.lesPieces.remove(existant);
            this.lesPieces.add(new ContenuPiece(existant.isEnSupplement(), nouvelleQuantite, piece, couleur));
        } else {
            this.lesPieces.add(cible);
        }
    }
}
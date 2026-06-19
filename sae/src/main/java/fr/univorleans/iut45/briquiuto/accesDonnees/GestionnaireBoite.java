package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import fr.univorleans.iut45.briquiuto.metier.Boite;
import fr.univorleans.iut45.briquiuto.metier.BoiteComposee;
import fr.univorleans.iut45.briquiuto.metier.Piece;
import fr.univorleans.iut45.briquiuto.metier.Couleur;
import fr.univorleans.iut45.briquiuto.metier.Figurine;
import fr.univorleans.iut45.briquiuto.metier.Contenu;
import fr.univorleans.iut45.briquiuto.metier.ContenuPiece;
import fr.univorleans.iut45.briquiuto.metier.Theme;
import fr.univorleans.iut45.briquiuto.metier.Categorie;
import fr.univorleans.iut45.briquiuto.metier.BoitePersonnalisee;


public class GestionnaireBoite {
    private Set<Boite> lesBoites;
    private Set<Piece> lesPieces;
    private Set<Couleur> lesCouleurs;
    private Set<Figurine> lesFigurines;
    private Set<Contenu> lesContenus;
    private Set<ContenuPiece> lesContenusPieces;
    private Set<Categorie> lesCategories;


    public GestionnaireBoite(){
        this.lesBoites = new HashSet<>();
        this.lesPieces = new HashSet<>();
        this.lesCouleurs = new HashSet<>();
        this.lesFigurines = new HashSet<>();
        this.lesContenus = new HashSet<>();
        this.lesCategories = new HashSet<>();
        this.lesContenusPieces = new HashSet<>();
    }
    public void setLesBoites(Set<Boite> lesBoites){
        this.lesBoites = lesBoites;
    }
    public void setLesCategories(Set<Categorie> lesCategories){
        this.lesCategories = lesCategories;
    }
    public void setLesPieces(Set<Piece> lesPieces) {
        this.lesPieces = lesPieces;
    }
    public void setLesCouleurs(Set<Couleur> lesCouleurs) {
        this.lesCouleurs = lesCouleurs;
    }
    public void setLesFigurines(Set<Figurine> lesFigurines) {
        this.lesFigurines = lesFigurines;
    }
    public void setLesContenus(Set<Contenu> lesContenus) {
        this.lesContenus = lesContenus;
    }
    public void setLesContenusPieces(Set<ContenuPiece> lesContenusPieces){
        this.lesContenusPieces = lesContenusPieces;
    }
    public Categorie getCategorie(int idCat){
        for (Categorie categorie : lesCategories){
            if (categorie.getIdCat() == idCat){
                return categorie;
            }
        }
        return null;
    }
    public Set<Piece> getLesPieces() {
        return this.lesPieces;
    }
    public Set<Categorie> getLesCategories(){
        return this.lesCategories;
    }
    public Set<Couleur> getLesCouleurs() {
        return this.lesCouleurs;
    }
    public Set<Figurine> getLesFigurines() {
        return this.lesFigurines;
    }
    public Set<Contenu> getLesContenus() {
        return this.lesContenus;
    }
    public Set<ContenuPiece> getLesContenusPieces() {
        return this.lesContenusPieces;
    }
    public Set<Boite> getAllBoites(){
        return this.lesBoites;
    }
    public void ajouterBoite(Boite boite){
        this.lesBoites.add(boite);
    }
    public void ajouterPiece(Piece piece){
        this.lesPieces.add(piece);
    }
    public void ajouterCouleur(Couleur couleur){
        this.lesCouleurs.add(couleur);
    }
    public void ajouterFigurine(Figurine figurine){
        this.lesFigurines.add(figurine);
    }
    public void ajouterContenu(Contenu contenu){
        this.lesContenus.add(contenu);
    }
    public void ajouterContenuPiece(ContenuPiece contenuPiece){
        this.lesContenusPieces.add(contenuPiece);
    }
    public void ajouterCategorie(Categorie categorie){
        this.lesCategories.add(categorie);
    }
    public boolean isToutesLesPiecesExistante(Set<ContenuPiece> lesPieces){
        return this.lesContenusPieces.containsAll(lesPieces);
    }
    public List<Boite> getBoiteByNomLike(String nomBoite){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getNomBoite().contains(nomBoite)){
                resultat.add(boite);
            }
        }
        return resultat;
    }

    public boolean estDejaUtilise (String nomBoite){
        for (Boite boite: this.lesBoites){
            if (boite.getNomBoite().equals(nomBoite)){
                return true;
            }
        }
        return false;
    }
    public List<Boite> getBoiteByNbPieces(int nbPieces){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite : this.lesBoites){
            if (boite.getNbPieces() == nbPieces){
                resultat.add(boite);
            }
        }
        return resultat;
    }

    public List<Boite> getBoiteByAnnee(int annee){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite : this.lesBoites){
            if (boite.getAnnee() == annee){
                resultat.add(boite);
            }
        }
        return resultat;
    }


    public Boite getBoiteByNum(String numBoite){
        for (Boite boite: this.lesBoites){
            if (boite.getNumBoite().equals(numBoite)){
                return boite;
            }
        }
        return null;
    }
    public List<Boite> getBoiteByYear(int annee){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getAnnee() == annee){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<BoitePersonnalisee> getBoitePersonnalisee(){
        List<BoitePersonnalisee> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite instanceof BoitePersonnalisee){
                resultat.add((BoitePersonnalisee) boite);
            }
        }
        return resultat;
    }
    public List<Piece> getPiecesByCouleur(Couleur couleur){
        List<Piece> resultat = new ArrayList<>();
        for (ContenuPiece piece: this.lesContenusPieces){
            if (piece.getCouleur().equals(couleur)){
                resultat.add(piece.getPiece());
            }
        }
        return resultat;
    }

    public List<Boite> getBoitesByNomTheme(String nomTheme){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getTheme().getNomTheme().equals(nomTheme)){
                resultat.add(boite);
            }
        }
        return resultat;
    }

    public List<Boite> getBoitesByNomPiece(String nomPiece){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.contientPiece(nomPiece)){
                resultat.add(boite);
            }
        }
        return resultat;
    }

    public List<Boite> getBoitesByTheme(Theme theme){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getTheme().equals(theme)){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<BoiteComposee> getBoitesComposee(){
        List<BoiteComposee> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite instanceof BoiteComposee){
                resultat.add((BoiteComposee) boite);
            }
        }
        return resultat;

    }




}

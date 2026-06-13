package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.ArrayList;
import java.util.List;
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
    private List<Boite> lesBoites;
    private List<Piece> lesPieces;
    private List<Couleur> lesCouleurs;
    private List<Figurine> lesFigurines;
    private List<Contenu> lesContenus;
    private List<ContenuPiece> lesContenusPieces;
    private List<Categorie> lesCategories;


    public GestionnaireBoite(){
        this.lesBoites = new ArrayList<>();
        this.lesPieces = new ArrayList<>();
        this.lesCouleurs = new ArrayList<>();
        this.lesFigurines = new ArrayList<>();
        this.lesContenus = new ArrayList<>();
        this.lesCategories = new ArrayList<>();
        this.lesContenusPieces = new ArrayList<>();
    }
    public void setLesBoites(List<Boite> lesBoites){
        this.lesBoites = lesBoites;
    }
    public void setLesCategories(List<Categorie> lesCategories){
        this.lesCategories = lesCategories;
    }
    public void setLesPieces(List<Piece> lesPieces) {
        this.lesPieces = lesPieces;
    }
    public void setLesCouleurs(List<Couleur> lesCouleurs) {
        this.lesCouleurs = lesCouleurs;
    }
    public void setLesFigurines(List<Figurine> lesFigurines) {
        this.lesFigurines = lesFigurines;
    }
    public void setLesContenus(List<Contenu> lesContenus) {
        this.lesContenus = lesContenus;
    }
    public void setLesContenusPieces(List<ContenuPiece> lesContenusPieces){
        this.lesContenusPieces = lesContenusPieces;
    }
    public List<Piece> getLesPieces() {
        return this.lesPieces;
    }
    public List<Categorie> getLesCategories(){
        return this.lesCategories;
    }
    public List<Couleur> getLesCouleurs() {
        return this.lesCouleurs;
    }
    public List<Figurine> getLesFigurines() {
        return this.lesFigurines;
    }
    public List<Contenu> getLesContenus() {
        return this.lesContenus;
    }
    public List<ContenuPiece> getLesContenusPieces() {
        return this.lesContenusPieces;
    }
    public List<Boite> getAllBoites(){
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

    public List<Boite> getBoiteByNom(String nomBoite){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getNomBoite().equals(nomBoite)){
                resultat.add(boite);
            }
        }
        return resultat;
    }
    public List<Boite> getBoiteByNum(String numBoite){
        List<Boite> resultat = new ArrayList<>();
        for (Boite boite: this.lesBoites){
            if (boite.getNumBoite().equals(numBoite)){
                resultat.add(boite);
            }
        }
        return resultat;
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

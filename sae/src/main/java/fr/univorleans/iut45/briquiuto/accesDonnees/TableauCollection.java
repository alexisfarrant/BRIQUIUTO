package fr.univorleans.iut45.briquiuto.accesDonnees;

import fr.univorleans.iut45.briquiuto.metier.Boite;

public class TableauCollection {
    private final Boite boite;
    private final int quantite;

    public TableauCollection(Boite boite, int quantite) {
        this.boite = boite;
        this.quantite = quantite;
    }

    // Ces getters vont être utilisés par le PropertyValueFactory !
    public String getNomBoite() { return boite.getNomBoite(); }
    public String getNomTheme() { return boite.getNomTheme(); }
    public String getNombrePieces() { return boite.getNombrePieces(); }
    public String getStrAnnee() { return boite.getStrAnnee(); }
    public String getQuantite() { return quantite+""; }
    public Boite getBoite() { return boite; }
    
}

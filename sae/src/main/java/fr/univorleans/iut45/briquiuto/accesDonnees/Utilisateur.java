package fr.univorleans.iut45.briquiuto.accesDonnees;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.util.HashMap;
import java.util.Map;

public class Utilisateur {

    private String identifiant;
    private String role;
    private Map<Integer, Integer> collection;

    public Utilisateur(String identifiant, String role) {
        this.identifiant = identifiant;
        this.role = role;
        this.collection = new HashMap<>();
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getRole(){
        return this.role;
    }


    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public Map<Integer, Integer> getCollection() {
        return collection;
    }

    public void ajouterBoite(int numBoite, int quantite) {
        this.collection.put(numBoite, quantite);
    }
}
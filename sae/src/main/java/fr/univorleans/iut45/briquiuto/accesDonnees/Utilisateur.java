package fr.univorleans.iut45.briquiuto.accesDonnees;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.util.HashMap;
import java.util.Map;

public class Utilisateur {

    private final StringProperty identifiant;
    private final Map<Integer, Integer> collection;

    public Utilisateur(String identifiant) {
        this.identifiant = new SimpleStringProperty(identifiant);
        this.collection = new HashMap<>();
    }

    public String getIdentifiant() {
        return identifiant.get();
    }


    public StringProperty identifiantProperty() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant.set(identifiant);
    }

    public Map<Integer, Integer> getCollection() {
        return collection;
    }

    public void ajouterBoite(int numBoite, int quantite) {
        this.collection.put(numBoite, quantite);
    }
}
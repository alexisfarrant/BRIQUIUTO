package fr.univorleans.iut45.briquiuto.interfaceutilisateur;
import fr.univorleans.iut45.briquiuto.*;
import fr.univorleans.iut45.briquiuto.accesDonnees.*;

public class TestInterface {

    public static void main(String[] args) {
        Catalogue cat = null;
        InterfaceUtilisateur ui = new InterfaceUtilisateur(cat);
        ui.lancer();
    }
}
package fr.univorleans.iut45.briquiuto.metier;

public class TestInterface {

    public static void main(String[] args) {
        Catalogue cat = new cat(null,null) ;
        InterfaceUtilisateur ui = new InterfaceUtilisateur(cat);
        ui.lancer();
    }
}
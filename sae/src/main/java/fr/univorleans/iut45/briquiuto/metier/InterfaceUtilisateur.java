package fr.univorleans.iut45.briquiuto.metier;
import java.util.Scanner;

public class InterfaceUtilisateur {
    
    private boolean stop;
    private Scanner scanner;
    private Catalogue monCatalogue;
    private Boite boiteEnMemoire;

    public InterfaceUtilisateur(Catalogue catalogue) {
        this.stop = false;
        this.scanner = new Scanner(System.in);
        this.monCatalogue = catalogue;
        this.boiteEnMemoire = null;
    }


    public void lancer() {
        this.monCatalogue.chargerBaseDeDonnees();
        while (!stop) {
            afficherMenuPrincipal();
            String choix = getRequete("Votre choix : ");
            traiterChoixPrincipal(choix);
        }
        System.out.println("Au revoir !");
    }

    private void afficherMenuPrincipal() {
        System.out.println("\n╭─────────────────────────────────────────╮");
        System.out.println("│             MENU PRINCIPAL              │");
        System.out.println("╰─────────────────────────────────────────╯");
        System.out.println("│ 1: Espace Utilisateur (Collectionneur)  │");
        System.out.println("│ 2: Espace Administrateur (Gestion)      │");
        System.out.println("│ Q: Quitter                              │");
        System.out.println("╰─────────────────────────────────────────╯");
    }

    private void traiterChoixPrincipal(String choix) {
        switch (choix) {
            case "1":
                menuUtilisateur();
                break;
            case "2":
                menuAdministrateur();
                break;
            case "q":
                this.stop = true;
                break;
            default:
                System.out.println("Choix invalide. Veuillez réessayer.");
        }
    }

    private void menuUtilisateur() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╭─────────────────────────────────────────╮");
            System.out.println("│          ESPACE COLLECTIONNEUR          │");
            System.out.println("╰─────────────────────────────────────────╯");
            System.out.println("│ 1 : Rechercher une boîte par nom        │");
            System.out.println("│ 2 : Rechercher une boîte par numero     │");
            System.out.println("│ 3 : Consulter le détail d'une boîte     │");
            System.out.println("│ 4 : Explorer par thèmes / sous-thèmes   │");
            System.out.println("│ 5 : Rechercher les boîtes via une pièce │");
            System.out.println("│ 6 : Ajouter une boîte à ma collection   │");
            System.out.println("│ 7 : Marquer boîte (Complète/Incomplète) │");
            System.out.println("│ 8 : Liste des pièces manquantes         │");
            System.out.println("│ 9 : Composer une boîte personnalisée    │");
            System.out.println("│ R : Retour au menu principal            │");
            System.out.println("╰─────────────────────────────────────────╯");

            String choix = getRequete("Votre choix (Collectionneur) : ");
            
            if (choix.equals("r")) {
                retour = true;
                continue;
            }

            traiterChoixUtilisateur(choix);
        }
    }

    private void traiterChoixUtilisateur(String choix) {
        switch (choix) {
            case "1":
                String nom = getMot("Quel est le nom de votre boîte ?");
                System.out.println(this.monCatalogue.gboites.getBoiteByNom(nom));
                break;
            case "2":
                String nom = getMot("Quel est le numero de votre boîte ?");
                System.out.println(this.monCatalogue.gboites.getBoiteByNum(nom));
                break;
            case "3":
                System.err.println("à faire");
                break;
            case "4":
                System.err.println("à faire");
                break;
            case "5":
                System.err.println("à faire");
                break;
            case "6":
                System.err.println("à faire");
                break;
            case "7":
                System.err.println("à faire");
                break;
            case "8":
                System.err.println("à faire");
                break;
            case "9":
                System.err.println("à faire");
                break;
            default:
                System.out.println("Option inconnue.");
        }
    }

    private void menuAdministrateur() {
        boolean retour = false;
        while (!retour) {
            System.out.println("\n╭─────────────────────────────────────────╮");
            System.out.println("│          ESPACE ADMINISTRATEUR          │");
            System.out.println("╰─────────────────────────────────────────╯");
            System.out.println("│ 1 : Ajouter une nouvelle boîte          │");
            System.out.println("│ 2 : Ajouter une pièce (avec catégorie)  │");
            System.out.println("│ 3 : Créer un thème ou sous-thème        │");
            System.out.println("│ 4 : Mettre à jour le contenu d'une boîte│");
            System.out.println("│ R : Retour au menu principal            │");
            System.out.println("╰─────────────────────────────────────────╯");

            String choix = getRequete("Votre choix (Admin) : ");
            
            if (choix.equals("r")) {
                retour = true;
                continue;
            }

            traiterChoixAdministrateur(choix);
        }
    }

    private void traiterChoixAdministrateur(String choix) {
        switch (choix) {
            case "1":

                break;
            case "2":
                System.out.println("à faire");
                break;
            case "3":
                System.out.println("à faire");
                break;
            case "4":
                System.err.println("à faire");
                break;
            default:
                System.out.println("Option inconnue.");
        }
    }

    public String getRequete(String message) {
        System.out.print(message);
        if (scanner.hasNextLine()) {
            return scanner.nextLine().strip().toLowerCase();
        }
        return "";
    }
    
    public String getMot(String message) {
        System.out.print(message);
        if (scanner.hasNextLine()) {
            return scanner.nextLine().strip();
        }
        return "";
    }



    public void afficherResultat(String resultat){
        System.out.println(resultat);
    }
}
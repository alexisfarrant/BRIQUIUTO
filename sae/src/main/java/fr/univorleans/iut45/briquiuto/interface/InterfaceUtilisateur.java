import java.util.Scanner;


public class InterfaceUtilisateur {
    
    // private Catalogue catalogue;
    private boolean stop;
    private boolean commande_faite;

    // public InterfaceUtilisateur(Catalogue catalogue) {
    //     this.catalogue = catalogue;
    // }

    public InterfaceUtilisateur() { // Temporaire
        stop = false;
        commande_faite = false;
    }

    public void afficherMenu() {

        commande_faite = false;

        System.out.println("╭─────────────────────────╮");
		System.out.println("│ Menu principal	  │");
		System.out.println("╰─────────────────────────╯");
		System.out.println("╭─────────────────────────╮");
		System.out.println("│                         │");
		System.out.println("│ 1: Truc 1               │");
		System.out.println("│                         │");
		System.out.println("│ 2: Truc 2               │");
		System.out.println("│                         │");
		System.out.println("│ Q: quitter              │");
		System.out.println("│                         │");
		System.out.println("╰─────────────────────────╯");

        getRequete();

    }

    public void afficherResultat(String resultat){
        System.out.println("Voici le résultat de votre requête");
        System.out.println(resultat);
    }

    public String getRequete(){
        System.out.println("Ecris un truc");
        String commande_brute = System.console().readLine();
		String commande = commande_brute.strip().toLowerCase();
        return commande;
    }
}

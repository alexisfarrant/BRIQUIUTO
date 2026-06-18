package fr.univorleans.iut45.briquiuto.interfaceutilisateur;
import java.sql.SQLException;
import java.util.*;
import fr.univorleans.iut45.briquiuto.metier.*;
import fr.univorleans.iut45.briquiuto.accesDonnees.*;
import fr.univorleans.iut45.briquiuto.exception.ExceptionBoiteDejaExistante;
import fr.univorleans.iut45.briquiuto.exception.ExceptionPiecePasCharger;


public class InterfaceUtilisateur {
    
    private boolean stop;
    private Scanner scanner;
    private Catalogue monCatalogue;
    private Boite boiteEnMemoire;
    private List<Boite> maCollection;

    public InterfaceUtilisateur(Catalogue catalogue) {
        this.stop = false;
        this.scanner = new Scanner(System.in);
        this.monCatalogue = catalogue;
        this.maCollection = new ArrayList<>();
        this.boiteEnMemoire = null;
    }


    public void lancer(){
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

    private void traiterChoixPrincipal(String choix){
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

    private void menuUtilisateur(){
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
            System.out.println("│ 10 : Charger les données                │");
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

    private void traiterChoixUtilisateur(String choix){
        switch (choix) {
            case "1":
                String nom = getMot("Quel est le nom de votre boîte ?");
                System.out.println(this.monCatalogue.getGestionnaireBoites().getBoiteByNomLike(nom));
                break;
            case "2":
                String num = getMot("Quel est le numero de votre boîte ?");
                boiteEnMemoire = this.monCatalogue.getGestionnaireBoites().getBoiteByNum(num);
                System.out.println(boiteEnMemoire);
                break;
            case "3":
                if(boiteEnMemoire != null){
                    System.out.println(boiteEnMemoire);
                }else{
                    System.err.println("Vous n'avez pas pris de boîte");
                }
                break;
            case "4":

                String theme = getMot("Quel est le numero de votre theme ?");
                Theme monTheme = this.monCatalogue.getGestionnaireThemes().getTheme(theme);
                afficherResultats(this.monCatalogue.rechercheBoiteParTheme(monTheme));

                break;
            case "5":
                String numPiece = getMot("Quel est le numero de votre pièce ?");
                
                Piece mapiece = null;
                for (Piece p : monCatalogue.getGestionnaireBoites().getLesPieces()) {
                    if (p.getNumPiece().equals(numPiece)) {
                        mapiece = p;
                        break;
                    }
                }

                List<Boite> resultats = new ArrayList<>();

                if (mapiece != null) {
                    for (Boite boite : monCatalogue.getGestionnaireBoites().getAllBoites()) {
                        if (boite.getContenu() != null && boite.getContenu().getContenuPieces() != null) {
                            for (ContenuPiece cp : boite.getContenu().getContenuPieces()) {
                                if (cp.getPiece().equals(mapiece)) {
                                    resultats.add(boite);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    System.out.println("Aucune pièce trouvée avec le numéro : " + numPiece);
                }

                afficherResultats(resultats);
                break;
            case "6":
                if (boiteEnMemoire != null) {
                    this.maCollection.add(boiteEnMemoire);
                    System.out.println("Boite"+ boiteEnMemoire.getNomBoite() +" ajoutée à votre collection");
                }else{
                    System.out.println("Vous n'avez pas pris de boîte");
                }
                break;
            case "7":
                boiteEnMemoire.marquerCompleteIncomplete();;
                if (boiteEnMemoire.isComplete()){
                    System.out.println("Boîte marquée COMPLETE");
                } else {
                    System.out.println("Boîte marquée INCOMPLETE");
                }
                break;
            case "8":
                if (boiteEnMemoire != null && boiteEnMemoire.getContenu() != null) {
                    List<ContenuPiece> piecesPossedees = new ArrayList<>((Set<ContenuPiece>) boiteEnMemoire.getContenu().getContenuPieces());
                    List<ContenuPiece> piecesManquantes = monCatalogue.getPiecesManquantes(piecesPossedees, boiteEnMemoire);
                    afficherResultats(piecesManquantes);
                } else {
                    System.out.println("Vous n'avez pas pris de boîte ou la boîte n'a pas de contenu.");
                }
            break;
            case "9":  //TODO : 9: Composer une boîte personnalisée (WIP)
                String nomBoite = getMot("Quel est le nom de votre boîte personnalisée ?");

                Map<String, List<Integer>> lesPieces = new HashMap<>(); 

                String finMettrePieces = getMot("Voulez-vous mettre des pièces dans votre boîte personnalisée ? (oui/non) : ");
                
                while (finMettrePieces.equals("oui")) {
                    String numPieceBoite = getMot("Quel est le numero de votre pièce ?");
                    int couleurPieceBoite = Integer.parseInt(getMot("Quelle couleur ?"));
                    int quantitePieceBoite = Integer.parseInt(getMot("Combien de pièces ?"));

                    List<Integer> infosPiece = new ArrayList<>();
                    infosPiece.add(couleurPieceBoite);   
                    infosPiece.add(quantitePieceBoite);  

                    lesPieces.put(numPieceBoite, infosPiece);
                    
                    finMettrePieces = getMot("Voulez-vous mettre d'autres pièces dans votre boîte personnalisée ? (oui/non) : ");
                }
                
                Set<ContenuPiece> contenusPieces = this.monCatalogue.getLesContenusPieces(lesPieces);
                
                try {
                    monCatalogue.composerBoitePersonnalise(nomBoite, contenusPieces);
                } catch (SQLException e) {
                    System.out.println(e);
                    System.out.println("Erreur SQL inatendue");
                }
                catch (ExceptionBoiteDejaExistante e) {
                    System.out.println("Une boite du même nom existe déjà");
                }catch (ExceptionPiecePasCharger e) {
                    System.out.println("Une des pieces spécifiés n'est pas chargée en memoire");
                }
                
                
            break;
            case "10":
                
                menuCharger();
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
            System.out.println("│ 4 : Sélectionner une boîte par numéro   │");
            System.out.println("│ 5 : Mettre à jour le contenu d'une boîte│");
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


private void menuCharger() {
        boolean retour = false;
        while (!retour) {

            // faire une option charger par theme (public void chargerBoiteParTheme(String nomTheme) throws SQLException)
                // charger avec un identifiant de boite (public void chargerBoite(String idBoite) throws SQLException)
                // charger avec une piece précise avec la couleur (public void chargerBoiteParPiece(String numPiece, int idCoul) throws SQLException)
                // charger avec une piece précise (public void chargerBoiteParPiece(String idPiece) throws SQLException) (demande juste l'identifiant de la piece)
                
                // pour preciser ça charge dans les gestionnaires
            System.out.println("\n╭─────────────────────────────────────────────╮");
            System.out.println("│                  MENU CHARGER                 │");
            System.out.println("╰───────────────────────────────────────────────╯");
            System.out.println("│ 1 : Charger une boîte par thème               │");
            System.out.println("│ 2 : Charger une boîte par identifiant         │");
            System.out.println("│ 3 : Charger une boîte par pièce avec couleur  │");
            System.out.println("│ 4 : Charger une boîte par pièce               │");
            System.out.println("│ R : Retour au menu principal                  │");
            System.out.println("╰───────────────────────────────────────────────╯");

            String choix = getRequete("Votre choix : ");
            
            if (choix.equals("r")) {
                retour = true;
                continue;
            }

            traiterChoixCharger(choix);
        }
    }
    private void traiterChoixCharger(String choix) {
        switch (choix) {
            case "1":
                String nomTheme = getMot("Quel est le nom du thème ?");
                try {
                    this.monCatalogue.chargerBoiteParTheme(nomTheme);
                    System.out.println("Boîtes chargées par thème : " + nomTheme);
                } catch (Exception e) {
                    System.out.println("Erreur lors du chargement des boîtes par thème : " + e.getMessage());
                }
                break;
            case "2":
                String idBoite = getMot("Quel est l'identifiant de la boîte ?");
                try {
                    this.monCatalogue.chargerBoite(idBoite);
                    System.out.println("Boîte chargée avec l'identifiant : " + idBoite);
                } catch (Exception e) {
                    System.out.println("Erreur lors du chargement de la boîte : " + e.getMessage());
                }
                break;
            case "3":
                String numPiece = getMot("Quel est le numéro de la pièce ?");
                int idCoul = Integer.parseInt(getMot("Quel est l'identifiant de la couleur ?"));
                try {
                    // this.monCatalogue.chargerBoiteParPiece(numPiece, idCoul);
                    System.out.println("Boîtes chargées par pièce : " + numPiece + " avec couleur ID : " + idCoul);
                } catch (Exception e) {
                    System.out.println("Erreur lors du chargement des boîtes par pièce et couleur : " + e.getMessage());
                }
                break;
            case "4":
                String idPiece = getMot("Quel est l'identifiant de la pièce ?");
                try {
                    this.monCatalogue.chargerBoiteParPiece(idPiece);
                    System.out.println("Boîtes chargées par pièce avec identifiant : " + idPiece);
                } catch (Exception e) {
                    System.out.println("Erreur lors du chargement des boîtes par pièce : " + e.getMessage());
                }
                break;
            default:
                System.out.println("Option inconnue.");
        }
    }

    private void traiterChoixAdministrateur(String choix) {
        switch (choix) {
            case "1":

                String nom = getMot("Quel est le nom de votre boîte ?");
                int annee = Integer.parseInt(getMot("Quel est l'année de votre boîte ?"));
                int nbPieces = Integer.parseInt(getMot("Combien de pièces contient votre boîte ?"));
                String theme = getMot("Quel est le numero de votre theme ?");
                Theme monTheme = this.monCatalogue.getGestionnaireThemes().getTheme(theme);
                int numBoite = this.monCatalogue.getGestionnaireBoites().getAllBoites().size() + 1;
                String numBoiteStr = String.valueOf(numBoite);
                Boite nouvelleBoite = new Boite(numBoiteStr, nom, annee, nbPieces, monTheme, null);
                this.monCatalogue.getGestionnaireBoites().ajouterBoite(nouvelleBoite);
                System.out.println("Boîte ajoutée : " + nouvelleBoite);
                boiteEnMemoire = nouvelleBoite;

                break;
            case "2": 
                String numPiece = getMot("Quel est le numero de votre pièce ?");
                String nomPiece = getMot("Quel est le nom de votre pièce ?");
                String categorie = getMot("Quel est la catégorie de votre pièce ?");
                Categorie maCategorie = new Categorie(monCatalogue.getGestionnaireBoites().getLesCategories().size()+1,categorie);
                Piece nouvellePiece = new Piece(numPiece, nomPiece, maCategorie);
                this.monCatalogue.getGestionnaireBoites().ajouterPiece(nouvellePiece);
                System.out.println("Pièce ajoutée : " + nouvellePiece);

                break;
            case "3":
                String nomTheme = getMot("Quel est le nom de votre thème ?");
                int numtheme = this.monCatalogue.getGestionnaireThemes().getAllTheme().size() + 1;
                String siParent = null;
                while (siParent == null || (!siParent.equals("oui") && !siParent.equals("non"))) {
                    siParent = getMot("Est-ce un sous-thème ? (oui/non) : ");
                }
                if (siParent.equals("oui")) {
                    String numThemeParent = getMot("Quel est le numero du thème parent ?");
                    Theme themeParent = this.monCatalogue.getGestionnaireThemes().getTheme(numThemeParent);
                    if (themeParent != null) {
                        Theme nouveauSousTheme = new Theme(numtheme, nomTheme, themeParent.getIdTheme());
                        this.monCatalogue.getGestionnaireThemes().ajouterTheme(nouveauSousTheme);
                        System.out.println("Sous-thème ajouté : " + nouveauSousTheme);
                    } else {
                        System.out.println("Thème parent non trouvé.");
                    }
                } else {
                    Theme nouveauTheme = new Theme(numtheme, nomTheme, 0);
                    this.monCatalogue.getGestionnaireThemes().ajouterTheme(nouveauTheme);
                    System.out.println("Thème ajouté : " + nouveauTheme);
                }
            break; 
            case "4":

                String num = getMot("Quel est le numero de votre boîte ?");
                boiteEnMemoire = this.monCatalogue.getGestionnaireBoites().getBoiteByNum(num);
                System.out.println(boiteEnMemoire);
                break;

            case "5": // TODO 5: Mettre à jour le contenu d'une boîte (WIP)
                String action = getMot("Voulez-vous ajouter ou retirer à la boîte ? (ajouter/retirer) : ");
                String  type = getMot("Voulez-vous agir sur une pièce, une figurine ou une boîte ? (piece/figurine/boite) : ");
                switch (type) {

                    case "piece":
                        if (boiteEnMemoire != null) {
                            String laPiece = getMot("Quel est le numero de la pièce à " + action + " au contenu ?");
                            Piece piece = null;
                            for (Piece p : monCatalogue.getGestionnaireBoites().getLesPieces()) {
                                if (p.getNumPiece().equals(laPiece)) {
                                    piece = p;
                                    break;
                                }
                            }
                            if (piece != null) {
                                if (action.equals("ajouter")) {
                                    boiteEnMemoire.getContenu().ajouterPiece(piece, 1);
                                    System.out.println("Pièce ajoutée au contenu de la boîte : " + piece);
                                } else if (action.equals("retirer")) {
                                    boiteEnMemoire.getContenu().retirerPiece(piece, 1);
                                    System.out.println("Pièce retirée du contenu de la boîte : " + piece);
                                } else {
                                    System.out.println("Action inconnue.");
                                }
                            } else {
                                System.out.println("Pièce non trouvée.");
                            }
                        } else {
                            System.out.println("Vous n'avez pas pris de boîte.");
                        }
                        break;
                    case "figurine":
                        if (boiteEnMemoire != null) {
                            String laFigurine = getMot("Quel est le numero de la figurine à " + action + " au contenu ?");
                            Figurine figurine = null;
                            for (Figurine f : monCatalogue.getGestionnaireBoites().getLesFigurines()) {
                                if (f.getIdFig().equals(laFigurine)) {
                                    figurine = f;
                                    break;
                                }
                            }
                            if (figurine != null) {
                                if (action.equals("ajouter")) {
                                    boiteEnMemoire.getContenu().ajouterFigurine(figurine, 1);
                                    System.out.println("Figurine ajoutée au contenu de la boîte : " + figurine);
                                } else if (action.equals("retirer")) {
                                    boiteEnMemoire.getContenu().retirerFigurine(figurine, 1);
                                    System.out.println("Figurine retirée du contenu de la boîte : " + figurine);
                                } else {
                                    System.out.println("Action inconnue.");
                                }
                            } else {
                                System.out.println("Figurine non trouvée.");
                            }
                        } else {
                            System.out.println("Vous n'avez pas pris de boîte.");
                        }
                        break;
                    case "boite":
                        if (boiteEnMemoire != null) {
                            String laBoite = getMot("Quel est le numero de la boîte à " + action + " au contenu ?");
                            Boite boite = this.monCatalogue.getGestionnaireBoites().getBoiteByNum(laBoite);
                            if (boite != null) {
                                if (action.equals("ajouter")) {
                                    boiteEnMemoire.getContenu().ajouterBoite(boite, 1);
                                    System.out.println("Boîte ajoutée au contenu de la boîte : " + boite);
                                } else if (action.equals("retirer")) {
                                    boiteEnMemoire.getContenu().retirerBoite(boite, 1);
                                    System.out.println("Boîte retirée du contenu de la boîte : " + boite);
                                } else {
                                    System.out.println("Action inconnue.");
                                }
                            } else {
                                System.out.println("Boîte non trouvée.");
                            }
                        } else {
                            System.out.println("Vous n'avez pas pris de boîte.");
                        }
                        break;

                default:
                    System.out.println("Option inconnue.");
                }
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



    public void afficherResultats(List liste){

        System.out.println("\n╭─────────────────────────────────────────╮");
        System.out.println("│                RESULTATS                │");

        for(int i = 0 ; i<liste.size(); i++){
            System.out.println(liste.get(i));

            if (i != liste.size()-1){
                System.out.println("───────────────────────────────────────────");
            }
        }

        System.out.println("╰─────────────────────────────────────────╯");

    }




}
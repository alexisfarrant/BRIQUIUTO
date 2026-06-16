package fr.univorleans.iut45.briquiuto.interfaceutilisateur;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class BriquIUTO extends Application {

    // ==========================================
    // ATTRIBUTS / ATTRIBUTES
    // ==========================================
    // Éléments globaux de l'application
    private Stage stage;
    private String profilActuel = "Visiteur";
    
    // Conteneurs des différentes vues (Scènes racines)
    private VBox vueConnexion;
    private BorderPane vueCollectionneur;
    private BorderPane vueAdministrateur;

    // Éléments de la vue Connexion
    private TextField txtIdentifiant;
    private PasswordField txtMotDePasse;
    private Button btnSeConnecter;

    // Éléments de la vue Collectionneur
    private TextField txtIdPiece;
    private Button btnAjouterPiece;
    private ListView<String> lvPiecesInventaire;

    // Éléments de la vue Administrateur
    private ListView<String> lvBoitesGlobales;
    private Button btnImporterBoite;
    private Button btnCreerTheme;


    // ==========================================
    // INITIALISATION & CYCLE DE VIE / LIFECYCLE
    // ==========================================
    @Override
    public void init() {
        // Initialisation des composants et des différentes interfaces de l'App
        this.vueConnexion = centerConnexion();
        this.vueCollectionneur = centerCollectionneur();
        this.vueAdministrateur = centerAdministrateur();
    }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.stage.setTitle("Briqu'IUT'O - Gestion de Lego");
        
        // Par défaut, on lance l'application sur l'écran de connexion
        this.modeConnexion();
        this.stage.show();
    }


    // ==========================================
    // CONSTRUCTIONS DES SCÈNES / SCENE BUILDERS
    // ==========================================
    /**
     * Méthode générique qui applique la structure globale (Menu + Header Logo + Contenu)
     */
    private Scene laScene(Pane contenuCentral, boolean afficherHeaderComplet) {
        BorderPane fenetrePrincipale = new BorderPane();

        // 1. Ajout de la barre de menu et du bandeau Logo/Titre si demandé
        if (afficherHeaderComplet) {
            VBox topContainer = new VBox();
            topContainer.getChildren().addAll(this.creerMenuBar(), this.creerBandeauLogoTitre());
            fenetrePrincipale.setTop(topContainer);
        }

        // 2. Ajout du contenu principal au milieu
        VBox conteneurMilieu = new VBox(contenuCentral);
        conteneurMilieu.setPadding(new Insets(15));
        fenetrePrincipale.setCenter(conteneurMilieu);

        return new Scene(fenetrePrincipale, 850, 600);
    }


    // ==========================================
    // COMPOSANTS DU MENU & HEADER / HEADER & MENUS
    // ==========================================
    private MenuBar creerMenuBar() {
        MenuBar menuBar = new MenuBar();
        
        Menu menuFichier = new Menu("Fichier");
        MenuItem menuDeconnexion = new MenuItem("Se déconnecter");
        menuDeconnexion.setOnAction(e -> modeConnexion());
        MenuItem menuQuitter = new MenuItem("Quitter");
        menuQuitter.setOnAction(e -> this.stage.close());
        menuFichier.getItems().addAll(menuDeconnexion, new SeparatorMenuItem(), menuQuitter);

        Menu menuOutils = new Menu("Outils");
        menuOutils.getItems().addAll(new MenuItem("Paramètres"), new MenuItem("Importer"));

        Menu menuAide = new Menu("?");
        MenuItem menuApropos = new MenuItem("À propos de Briqu'IUT'O");
        menuApropos.setOnAction(e -> popUpAPropos().showAndWait());
        menuAide.getItems().add(menuApropos);

        menuBar.getMenus().addAll(menuFichier, menuOutils, menuAide);
        return menuBar;
    }

    private BorderPane creerBandeauLogoTitre() {
        BorderPane bandeau = new BorderPane();
        bandeau.setPadding(new Insets(10, 15, 10, 15));
        bandeau.setStyle("-fx-background-color: #333333;"); // Fond sombre pour faire ressortir le logo

        // --- GAUCHE : Logo en brique LEGO + Titre ---
        HBox zoneGauche = new HBox(15);
        zoneGauche.setAlignment(Pos.CENTER_LEFT);

        // Simulation d'un logo de brique Lego rouge
        StackPane logoLego = new StackPane();
        Rectangle rect = new Rectangle(35, 35, Color.RED);
        rect.setArcWidth(5); rect.setArcHeight(5);
        Label txtLogo = new Label("IUT");
        txtLogo.setTextFill(Color.WHITE);
        txtLogo.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        logoLego.getChildren().addAll(rect, txtLogo);

        Label lblTitre = new Label("Briqu'IUT'O");
        lblTitre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        lblTitre.setTextFill(Color.WHITE);

        zoneGauche.getChildren().addAll(logoLego, lblTitre);
        bandeau.setLeft(zoneGauche);

        // --- DROITE : Statut du Profil connecté ---
        Label lblProfil = new Label("Profil actuel : " + this.profilActuel);
        lblProfil.setTextFill(Color.LIGHTGRAY);
        lblProfil.setStyle("-fx-font-style: italic;");
        BorderPane.setAlignment(lblProfil, Pos.CENTER);
        bandeau.setRight(lblProfil);

        return bandeau;
    }


    // ==========================================
    // VUE 1 : ACCUEIL / CONNEXION / LOGIN VIEW
    // ==========================================
    private VBox centerConnexion() {
        VBox v = new VBox(15);
        v.setAlignment(Pos.CENTER);
        v.setPadding(new Insets(30));

        Label title = new Label("Bienvenue, veuillez vous authentifier");
        title.setFont(Font.font("Arial", 16));

        txtIdentifiant = new TextField();
        txtIdentifiant.setPromptText("Identifiant (tapez 'admin' ou autre)");
        txtIdentifiant.setMaxWidth(250);

        txtMotDePasse = new PasswordField();
        txtMotDePasse.setPromptText("Mot de passe");
        txtMotDePasse.setMaxWidth(250);

        btnSeConnecter = new Button("Se connecter");
        btnSeConnecter.setStyle("-fx-background-color: #0078D7; -fx-text-fill: white;");
        // Logique d'aiguillage lors du clic
        btnSeConnecter.setOnAction(e -> {
            if (txtIdentifiant.getText().equalsIgnoreCase("admin")) {
                modeAdministrateur();
            } else {
                modeCollectionneur();
            }
        });

        Button btnInscrire = new Button("S'inscrire");

        v.getChildren().addAll(title, txtIdentifiant, txtMotDePasse, btnSeConnecter, btnInscrire);
        return v;
    }


    // ==========================================
    // VUE 2 : ESPACE COLLECTIONNEUR / COLLECTOR VIEW
    // ==========================================
    private BorderPane centerCollectionneur() {
        BorderPane b = new BorderPane();

        // Gauche : Propriétés de la boîte (Fiche descriptive)
        VBox zoneGauche = new VBox(10);
        zoneGauche.setPrefWidth(220);
        zoneGauche.setPadding(new Insets(0, 15, 0, 0));
        zoneGauche.setStyle("-fx-border-color: #ddd; -fx-border-width: 0 1 0 0;");

        Label titleProp = new Label("Modèle sélectionné :");
        titleProp.setStyle("-fx-font-weight: bold;");
        Label lblNom = new Label("Nom : Greg et sa maison");
        Label lblAnnee = new Label("Année : 2026");
        Label lblTheme = new Label("Thème : Fantaisie");
        zoneGauche.getChildren().addAll(titleProp, lblNom, lblAnnee, lblTheme);
        b.setLeft(zoneGauche);

        // Centre : Gestion des pièces de la collection
        VBox zoneCentrale = new VBox(10);
        zoneCentrale.setPadding(new Insets(0, 0, 0, 15));

        Label lblListe = new Label("Liste de vos pièces (Inventaire) :");
        lblListe.setStyle("-fx-font-weight: bold;");

        lvPiecesInventaire = new ListView<>();
        lvPiecesInventaire.getItems().addAll("ID #0001 - Brique 2x4 Bleue (x10)", "ID #0002 - Plaque 4x4 Rouge (x5)");

        HBox zoneFormulaire = new HBox(10);
        txtIdPiece = new TextField();
        txtIdPiece.setPromptText("Entrer un ID de pièce");
        btnAjouterPiece = new Button("Ajouter au stock");
        btnAjouterPiece.setStyle("-fx-background-color: #28a745; -fx-text-fill: white;");
        
        // Logique d'ajout locale
        btnAjouterPiece.setOnAction(e -> {
            if (!txtIdPiece.getText().isEmpty()) {
                lvPiecesInventaire.getItems().add("ID #" + txtIdPiece.getText() + " - Nouvelle Pièce (x1)");
                txtIdPiece.clear();
            }
        });
        
        zoneFormulaire.getChildren().addAll(txtIdPiece, btnAjouterPiece);
        zoneCentrale.getChildren().addAll(lblListe, lvPiecesInventaire, zoneFormulaire);
        
        b.setCenter(zoneCentrale);
        return b;
    }


    // ==========================================
    // VUE 3 : ESPACE ADMINISTRATEUR / ADMIN VIEW
    // ==========================================
    private BorderPane centerAdministrateur() {
        BorderPane b = new BorderPane();

        // Centre : Liste du catalogue général des Legos
        VBox zoneCentrale = new VBox(10);
        Label lblCat = new Label("Catalogue Global des Boîtes :");
        lblCat.setStyle("-fx-font-weight: bold;");
        
        lvBoitesGlobales = new ListView<>();
        lvBoitesGlobales.getItems().addAll("Boîte #1024 - Supercar Rouge", "Boîte #2026 - Greg et sa maison", "Boîte #5541 - Thème Super Mario");
        zoneCentrale.getChildren().addAll(lblCat, lvBoitesGlobales);
        b.setCenter(zoneCentrale);

        // Droite : Menu d'actions administrateur
        VBox zoneDroite = new VBox(15);
        zoneDroite.setPadding(new Insets(0, 0, 0, 15));
        zoneDroite.setPrefWidth(200);

        Label lblActions = new Label("Actions Administrateur :");
        lblActions.setStyle("-fx-font-weight: bold;");
        
        btnImporterBoite = new Button("Importer des boîtes");
        btnImporterBoite.setPrefWidth(180);
        btnCreerTheme = new Button("Créer un Thème");
        btnCreerTheme.setPrefWidth(180);

        zoneDroite.getChildren().addAll(lblActions, btnImporterBoite, btnCreerTheme);
        b.setRight(zoneDroite);

        return b;
    }


    // ==========================================
    // ROUTAGE & MODES D'AFFICHAGE / ROUTING
    // ==========================================
    public void modeConnexion() {
        this.profilActuel = "Visiteur";
        // On n'affiche pas la barre de menu complète sur la page de connexion
        this.stage.setScene(laScene(this.vueConnexion, false));
    }

    public void modeCollectionneur() {
        this.profilActuel = "Collectionneur";
        // Recréation de la scène pour mettre à jour le bandeau avec le bon profil
        this.stage.setScene(laScene(this.vueCollectionneur, true));
    }

    public void modeAdministrateur() {
        this.profilActuel = "Administrateur (Gestionnaire)";
        // Recréation de la scène pour mettre à jour le bandeau avec le bon profil
        this.stage.setScene(laScene(this.vueAdministrateur, true));
    }


    // ==========================================
    // BOITES DE DIALOGUE (ALERTS) / DIALOGS
    // ==========================================
    public Alert popUpAPropos() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("À propos");
        alert.setHeaderText("Briqu'IUT'O — Version 1.0");
        alert.setContentText("Application de gestion de briques LEGO.\nConçue pour l'IUT conformément aux maquettes fournies.");
        return alert;
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================
    public static void main(String[] args) {
        launch(args);
    }
}
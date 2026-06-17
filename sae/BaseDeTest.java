public class BaseDeTest {

    public static final String SCRIPT_SQL = """
        -- 1. NETTOYAGE (On supprime tout pour repartir à neuf)
        DROP TABLE IF EXISTS PIECEMANQUANTE, COLLECTION, UTILISATEUR CASCADE;
        DROP TABLE IF EXISTS CONTENIRB, CONTENIRF, CONTENIRP, CONTENU, BOITE, PIECE, FIGURINE, COULEUR, CATEGORIE, THEME CASCADE;

        -- 2. TABLES DU CATALOGUE LEGO
        CREATE TABLE THEME (
          idtheme   int NOT NULL,
          nomtheme  varchar(50),
          idtheme_pere int NULL,
          PRIMARY KEY (idtheme)
        );

        CREATE TABLE BOITE (
          numboite varchar(20) NOT NULL,
          nomboite varchar(100),
          annee    int,
          nbpieces int,
          idtheme  int NOT NULL,
          PRIMARY KEY (numboite)
        );

        CREATE TABLE CATEGORIE (
          idcat  int NOT NULL,
          nomcat varchar(50),
          PRIMARY KEY (idcat)
        );

        CREATE TABLE COULEUR (
          idcoul      int NOT NULL,
          nomcoul     varchar(200),
          RGB         varchar(6),
          transparent char(1),
          PRIMARY KEY (idcoul)
        );

        CREATE TABLE FIGURINE (
          idfig     varchar(12) NOT NULL,
          nomfig   varchar(150),
          nbparties int,
          PRIMARY KEY (idfig)
        );

        CREATE TABLE CONTENU (
          idcont   int NOT NULL,
          version  int,
          numboite varchar(20),
          idfig varchar(12),
          PRIMARY KEY (idcont)
        );

        CREATE TABLE CONTENIRB (
          idcont    int NOT NULL,
          numboite  varchar(20) NOT NULL,
          quantiteb int,
          PRIMARY KEY (idcont, numboite)
        );

        CREATE TABLE CONTENIRF (
          idcont    int NOT NULL,
          idfig     varchar(12) NOT NULL,
          quantitef int,
          PRIMARY KEY (idcont, idfig)
        );

        CREATE TABLE CONTENIRP (
          idcont        int NOT NULL,
          numpiece      varchar(20) NOT NULL,
          idcoul        int NOT NULL,
          en_supplement char(1) NOT NULL,
          quantitep     int,
          PRIMARY KEY (idcont, numpiece, idcoul, en_supplement)
        );

        CREATE TABLE PIECE (
          numpiece varchar(20) NOT NULL,
          nompiece varchar(250),
          idcat    int NOT NULL,
          PRIMARY KEY (numpiece)
        );

        -- 3. TABLES DE L'APPLICATION (UTILISATEURS ET COLLECTIONS)
        CREATE TABLE UTILISATEUR (
            identifiant VARCHAR(50),
            motdepasse VARCHAR(255),
            role VARCHAR(20),
            PRIMARY KEY (identifiant)
        );

        CREATE TABLE COLLECTION (
            idutilisateur VARCHAR(50),
            numboite VARCHAR(50),
            quantitepossedee INT,
            PRIMARY KEY (idutilisateur, numboite)
        );

        CREATE TABLE PIECEMANQUANTE (
            idutilisateur VARCHAR(50), -- Changé en VARCHAR pour correspondre à l'identifiant de l'utilisateur
            numboite VARCHAR(50),
            numpiece VARCHAR(50),
            quantitemanquante INT,
            PRIMARY KEY (idutilisateur, numboite, numpiece)
        );

        -- 4. LES CLÉS ÉTRANGÈRES (FOREIGN KEYS)
        ALTER TABLE BOITE ADD FOREIGN KEY (idtheme) REFERENCES THEME (idtheme);
        ALTER TABLE CONTENIRB ADD FOREIGN KEY (numboite) REFERENCES BOITE (numboite);
        ALTER TABLE CONTENIRB ADD FOREIGN KEY (idcont) REFERENCES CONTENU (idcont);
        ALTER TABLE CONTENIRF ADD FOREIGN KEY (idfig) REFERENCES FIGURINE (idfig);
        ALTER TABLE CONTENIRF ADD FOREIGN KEY (idcont) REFERENCES CONTENU (idcont);
        ALTER TABLE CONTENIRP ADD FOREIGN KEY (idcoul) REFERENCES COULEUR (idcoul);
        ALTER TABLE CONTENIRP ADD FOREIGN KEY (numpiece) REFERENCES PIECE (numpiece);
        ALTER TABLE CONTENIRP ADD FOREIGN KEY (idcont) REFERENCES CONTENU (idcont);
        ALTER TABLE CONTENU ADD FOREIGN KEY (numboite) REFERENCES BOITE (numboite);
        ALTER TABLE CONTENU ADD FOREIGN KEY (idfig) REFERENCES FIGURINE (idfig);
        ALTER TABLE PIECE ADD FOREIGN KEY (idcat) REFERENCES CATEGORIE (idcat);
        ALTER TABLE THEME ADD FOREIGN KEY (idtheme_pere) REFERENCES THEME (idtheme);
        ALTER TABLE COLLECTION ADD FOREIGN KEY (idutilisateur) REFERENCES UTILISATEUR(identifiant);

        -- 5. JEU DE DONNÉES DE TEST
        INSERT INTO UTILISATEUR(identifiant, motdepasse, role) VALUES('admin', 'adminlego', 'admin');
        """;
}
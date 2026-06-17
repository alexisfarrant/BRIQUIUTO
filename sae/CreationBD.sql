CREATE DATABASE IF NOT EXISTS `APPLILEGO` DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE `APPLILEGO`;
USE `DBo22501394`;

DROP TABLE IF EXISTS PIECEMANQUANTE;
DROP TABLE IF EXISTS COLLECTION;
DROP TABLE IF EXISTS UTILISATEUR;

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
    idutilisateur INT,
    numboite VARCHAR(50),
    numpiece VARCHAR(50),
    quantitemanquante INT,
    PRIMARY KEY (idutilisateur, numboite, numpiece)
);

ALTER TABLE COLLECTION ADD FOREIGN KEY (idutilisateur) REFERENCES UTILISATEUR(identifiant);

INSERT INTO UTILISATEUR(identifiant, motdepasse, role) VALUES('admin', 'adminlego', 'admin');

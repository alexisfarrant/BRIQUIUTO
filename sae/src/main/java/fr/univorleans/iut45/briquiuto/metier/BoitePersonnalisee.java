package fr.univorleans.iut45.briquiuto.metier;

/**
 * Boite créée par l'utilisateur à partir de pieces existantes.
 * Hérite de Boite.
 */
public class BoitePersonnalisee extends Boite{
    /**
     * @param numBoite num de la boite (généré automatiquement)
     * @param nomBoite nom choisi par l'utilisateur
     * @param annee année de création
     * @param nbPieces nb de pieces
     * @param theme theme (peut etre null)
     * @param contenu contenu de la boite
     */
    public BoitePersonnalisee(String numBoite, String nomBoite, int annee, int nbPieces, Theme theme, Contenu contenu){
        super(numBoite, nomBoite, annee, nbPieces, theme, contenu);
    }
}
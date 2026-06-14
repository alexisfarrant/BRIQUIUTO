package fr.univorleans.iut45.briquiuto.metier;
/**
 * Boite composée, c'est un pack qui contient d'autres boites.
 * Hérite de Boite.
 */
public class BoiteComposee extends Boite{
    /**
     * @param numBoite num de la boite
     * @param nomBoite nom de la boite
     * @param annee année de sortie
     * @param nbPieces nb de pieces
     * @param theme theme de la boite
     * @param contenu contenu de la boite
     */
    public BoiteComposee(String numBoite, String nomBoite, int annee, int nbPieces, Theme theme, Contenu contenu){
        super(numBoite, nomBoite, annee, nbPieces, theme, contenu);
    }
}
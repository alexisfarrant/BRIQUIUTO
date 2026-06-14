package fr.univorleans.iut45.briquiuto.metier;
import java.util.Objects;

/**
 * Represente un theme lego (ex: Star Wars, City...).
 * Un theme peut avoir un theme parent (sous-theme).
 */
public class Theme {
    private int idTheme;
    private String nomTheme;
    private int themeParent;

    /**
     * @param idTheme id du theme
     * @param nomTheme nom du theme
     * @param themeParent id du theme parent (0 si c'est un theme racine)
     */
    public Theme(int idTheme, String nomTheme, int themeParent){
        this.idTheme = idTheme;
        this.nomTheme = nomTheme;
        this.themeParent = themeParent;
    }

    /** @return l'id du theme */
    public int getIdTheme(){ return this.idTheme; }

    /** @return le nom du theme */
    public String getNomTheme(){ return this.nomTheme; }

    /** @return l'id du theme parent (0 si racine) */
    public int getThemeParent(){ return this.themeParent; }

    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Theme)){return false;}
        Theme theme = (Theme) obj;
        return this.idTheme == theme.idTheme;
    }

    @Override
    public int hashCode(){ return Objects.hash(this.idTheme); }

    @Override
    public String toString(){
        return "le theme " + this.nomTheme + " num: " + this.idTheme + " a pour theme parent: " + this.themeParent;
    }
}
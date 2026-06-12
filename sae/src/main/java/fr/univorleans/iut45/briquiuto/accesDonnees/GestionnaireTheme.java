package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.*;

import fr.univorleans.iut45.briquiuto.metier.Theme;

public class GestionnaireTheme{
    private List<Theme> lesThemes;
    public GestionnaireTheme(){
        this.lesThemes=new ArrayList<>();
    }
    public GestionnaireTheme(List<Theme> lesThemes){
        this.lesThemes=lesThemes;
    }
    public Set<Theme> getAllTheme(){
        HashSet<Theme> themes = new HashSet<>();
        themes.addAll(this.lesThemes);
        return themes;
    }
    public Theme getTheme(String nomTheme){
        for (Theme t:this.lesThemes){
            if (t.getNomTheme().equals(nomTheme)){
                return t;
            }
        }
        return null;
    }
    public Theme getPremierThemeParent(Theme t) throws NullPointerException{
        if (t.getThemeParent()==null){throw new NullPointerException();}
        Theme tmp = t.getThemeParent();
        while (tmp.getThemeParent()!=null){
            tmp=tmp.getThemeParent();
        }
        return tmp;
    }
    public void ajouterTheme(Theme t){
        this.lesThemes.add(t);
    }

}

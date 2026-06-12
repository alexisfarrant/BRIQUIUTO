package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.*;

import fr.univorleans.iut45.briquiuto.metier.Theme;

public class GestionnaireTheme{
    private List<Theme> lesThemes;
    public GestionnaireTheme(){
        this.lesThemes=new ArrayList<>();
    }
    public GestionnaireTheme(List<Theme> l){
        this.lesThemes=l;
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
    public Theme getPremierThemeParent(Theme t){
        if (t.getThemegetThemeParent!=null){
        Theme tmp = t.getThemeParent();
        while (tmp.getThemeParent()!=null){
            tmp=tmp.getThemeParent();
        }
        return tmp;}
    }
    public void ajouterTheme(Theme t){
        this.lesThemes.add(t);
    }

}

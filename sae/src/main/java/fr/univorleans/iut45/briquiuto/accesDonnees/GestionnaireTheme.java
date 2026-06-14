package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.*;

import fr.univorleans.iut45.briquiuto.metier.Theme;

public class GestionnaireTheme{
    private List<Theme> lesThemes;
    public GestionnaireTheme(){
        this.lesThemes=new ArrayList<>();
    }
<<<<<<< HEAD
    public GestionnaireTheme(List<Theme> lesThemes){
        this.lesThemes=lesThemes;
    }
    public Set<Theme> getAllTheme(){
        HashSet<Theme> themes = new HashSet<>();
=======
    public List<Theme> getThemeAndSousThemes(Theme themeOriginal){
        List<Theme> lesThemesEtSousThemes = new ArrayList<>();
        for (Theme theme : lesThemes){
            if (this.isSousTheme(theme, themeOriginal)){
                lesThemesEtSousThemes.add(theme);
            }
        }
        return lesThemesEtSousThemes;
    }

    public Set<Theme> getAllTheme(){
        Set<Theme> themes = new HashSet<>();
>>>>>>> main
        themes.addAll(this.lesThemes);
        return themes;
    }
    public Theme getTheme(String nomTheme){
<<<<<<< HEAD
        for (Theme t:this.lesThemes){
            if (t.getNomTheme().equals(nomTheme)){
                return t;
=======
        for (Theme theme : this.lesThemes){
            if (theme.getNomTheme().equals(nomTheme)){
                return theme;
>>>>>>> main
            }
        }
        return null;
    }
<<<<<<< HEAD
    public Theme getPremierThemeParent(Theme t) throws NullPointerException{
        if (t.getThemeParent()==null){throw new NullPointerException();}
        Theme tmp = t.getThemeParent();
        while (tmp.getThemeParent()!=null){
            tmp=tmp.getThemeParent();
        }
        return tmp;
=======
    public Theme getTheme(int idTheme){
        for (Theme theme:this.lesThemes){
            if (theme.getIdTheme() == idTheme){
                return theme;
            }
        }
        return null;
    }
    public Theme getPremierThemeParent(Theme themeBase){
        Theme dernierTheme = themeBase;
        int idParent = dernierTheme.getThemeParent();
        while (idParent != 0){
        dernierTheme = this.getTheme(idParent);
        idParent = dernierTheme.getThemeParent();
    }
    return dernierTheme;
>>>>>>> main
    }
    public void ajouterTheme(Theme t){
        this.lesThemes.add(t);
    }
<<<<<<< HEAD
=======
    public boolean isSousTheme(Theme sousTheme, Theme theme){
        int parent = sousTheme.getThemeParent();
        while (parent != 0) {
            if (parent == theme.getIdTheme()){
                return true;
            }
            parent = this.getTheme(parent).getThemeParent();
        }
        return false;
    }
>>>>>>> main

}

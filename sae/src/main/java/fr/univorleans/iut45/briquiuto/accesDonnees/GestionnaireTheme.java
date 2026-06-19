package fr.univorleans.iut45.briquiuto.accesDonnees;
import java.util.*;

import fr.univorleans.iut45.briquiuto.metier.Theme;

public class GestionnaireTheme{
    private List<Theme> lesThemes;
    public GestionnaireTheme(){
        this.lesThemes=new ArrayList<>();
    }
    public boolean contientTheme(int idTheme){
        for (Theme theme : lesThemes){
            if (theme.getIdTheme() == idTheme){
                return true;
            }
        }
        return false;
    }


    public List<Theme> getThemeAndSousThemes(Theme themeOriginal){
        List<Theme> lesThemesEtSousThemes = new ArrayList<>();
        lesThemesEtSousThemes.add(themeOriginal);
        for (Theme theme : lesThemes){
            if (this.isSousTheme(theme, themeOriginal)){
                lesThemesEtSousThemes.add(theme);
            }
        }
        return lesThemesEtSousThemes;
    }

    public Set<Theme> getAllTheme(){
        Set<Theme> themes = new HashSet<>();
        themes.addAll(this.lesThemes);
        return themes;
    }
    public Theme getTheme(String nomTheme){
        for (Theme theme : this.lesThemes){
            if (theme.getNomTheme().equals(nomTheme)){
                return theme;
            }
        }
        return null;
    }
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
    }
    public void ajouterTheme(Theme t){
        this.lesThemes.add(t);
    }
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

}

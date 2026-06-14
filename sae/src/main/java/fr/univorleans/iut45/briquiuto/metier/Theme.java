package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;
import java.util.Objects;
<<<<<<< HEAD
public class Theme {
    private int idTheme;
    private String nomTheme;
    private Theme themeParent;
    private List<Theme> sousTheme;
    public Theme(int idTheme, String nomTheme, Theme themeParent, List<Theme> sousTheme){
        this.idTheme = idTheme;
        this.nomTheme = nomTheme;
        this.themeParent = themeParent;
        this.sousTheme = sousTheme;
=======

public class Theme {
    private int idTheme;
    private String nomTheme;
    private int themeParent;
    public Theme(int idTheme, String nomTheme, int themeParent){
        this.idTheme = idTheme;
        this.nomTheme = nomTheme;
        this.themeParent = themeParent;
>>>>>>> main
    }
    public int getIdTheme(){
        return this.idTheme;
    }
    public String getNomTheme(){
        return this.nomTheme;
    }
    public int getThemeParent(){
        return this.themeParent;
    }
<<<<<<< HEAD
    public List<Theme> getSousThemes(){
        return this.sousTheme;
    }
    public boolean isSousTheme(Theme theme){
        Theme parent = this.themeParent;
        while (!(parent == null)) {
            if (parent.equals(theme)){
                return true;
            }
            parent = parent.getThemeParent();
        }
        return false;
    }
=======
    
>>>>>>> main
    @Override
    public boolean equals(Object obj){
        if (obj==null){return false;}
        if (this==obj){return true;}
        if (!(obj instanceof Theme)){return false;}
        Theme theme = (Theme) obj;
        return this.idTheme == theme.idTheme;
    }
    @Override
    public int hashCode(){
        return Objects.hash(this.idTheme);
    }
<<<<<<< HEAD
=======
    @Override
    public String toString(){
        return "le theme " + this.nomTheme + " num: " + this.idTheme + " a pour theme parent: " + this.themeParent;
    }
>>>>>>> main
}

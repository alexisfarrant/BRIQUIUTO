package fr.univorleans.iut45.briquiuto.metier;
import java.util.List;
import java.util.Objects;

public class Theme {
    private int idTheme;
    private String nomTheme;
    private int themeParent;
    private List<Integer> sousTheme;
    public Theme(int idTheme, String nomTheme, int themeParent, List<Integer> sousTheme){
        this.idTheme = idTheme;
        this.nomTheme = nomTheme;
        this.themeParent = themeParent;
        this.sousTheme = sousTheme;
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
    public List<Integer> getSousThemes(){
        return this.sousTheme;
    }
    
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
    @Override
    public String toString(){
        return "le theme " + this.nomTheme + " num: " + this.idTheme + " a pour theme parent: " + this.themeParent;
    }
}

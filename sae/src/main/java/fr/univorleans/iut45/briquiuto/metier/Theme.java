public class Theme {
    private int idTheme;
    private String nomTheme;
    private Theme themeParent;
    public Theme(int idTheme, String nomTheme, Theme themeParent){
        this.idTheme = idTheme;
        this.nomTheme = nomTheme;
        this.themeParent = themeParent;
    }
    public int getIdTheme(){
        return this.idTheme;
    }
    public String getNomTheme(){
        return this.nomTheme;
    }
    public Theme getThemeParent(){
        return this.themeParent;
    }
}

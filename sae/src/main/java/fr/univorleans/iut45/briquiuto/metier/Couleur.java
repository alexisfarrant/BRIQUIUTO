public class Couleur{
    private int idCoul;
    private String nomCoul;
    private String rgb;
    private boolean transparent;
    public Couleur(int idCoul, String nomCoul, String rgb, boolean transparent){
        this.idCoul = idCoul;
        this.nomCoul = nomCoul;
        this.rgb = rgb;
        this.transparent = transparent;
    }
    public int getIdCoul(){
        return this.idCoul;
    }
    public String getNomCoul(){
        return this.nomCoul;
    }
    public String getRgb(){
        return this.rgb;
    }
    public boolean getTransparent(){
        return this.transparent;
    }
}
package padhiver;
public class Metier{
    public String nom;
    public int arme;
    public int armure;
    public int pvniv;
    public int magieniv;
    public Metier(String nom, int arme, int armure, int pvniv, int magieniv) {
        this.nom = nom;
        this.arme = arme;
        this.armure = armure;
        this.pvniv = pvniv;
        this.magieniv = magieniv;
    }
    public int getArme(){
        return this.arme;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setArme(int arme) {
        this.arme = arme;
    }
    public int getArmure() {
        return armure;
    }
    public void setArmure(int armure) {
        this.armure = armure;
    }
    public int getPvniv() {
        return pvniv;
    }
    public void setPvniv(int pvniv) {
        this.pvniv = pvniv;
    }
    public int getMagieniv() {
        return magieniv;
    }
    public void setMagieniv(int magieniv) {
        this.magieniv = magieniv;
    }
}
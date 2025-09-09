package padhiver;
public class Sort {
    protected String nom;
    protected int cout;
    protected int degats;
    public Sort(String nom, int cout, int degats) {
        this.nom = nom;
        this.cout = cout;
        this.degats = degats;
    }
    public int getCout() {
        return cout;
    }
    public int getDegats() {
        return degats;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setCout(int cout) {
        this.cout = cout;
    }
    public void setDegats(int degats) {
        this.degats = degats;
    }
}
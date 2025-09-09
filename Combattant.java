package padhiver;
public class Combattant extends Entite {
    protected int magie;
    protected int magieActuel;
    public Combattant(int magie, int magieAct, String nom, int pvTot, int pvAct){
        super(nom, pvTot, pvAct);
        this.magie = magie;
        this.magieActuel=magieAct;
    }
    
    public int getMagie() {
        return magie;
    }
    public int getMagieActuel() {
        return magieActuel;
    }
    public void setMagie(int magie) {
        this.magie = magie;
    }
    public void setMagieActuel(int magieActuel) {
        this.magieActuel = magieActuel;
    }
}
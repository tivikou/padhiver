package padhiver;
public class Monstre extends Combattant {
    protected int degats;
    protected Sort sort;
    public Monstre(int magie, int magieAct, String nom, int pvTot, int pvAct, int degats, Sort sort) {
        super(magie, magieAct, nom, pvTot, pvAct);
        this.degats = degats;
        this.sort = sort;
    }
    public int getMonstre_degats(){
        return this.degats;
    }
    

}
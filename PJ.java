package padhiver;
public class PJ extends Combattant implements Action{
    protected Metier metier;
    protected int niveau;
    protected Lieu position;
    public PJ(int magie, int magieAct, String nom, int pvTot, int pvAct, Lieu pos, Metier metier, int niveau) {
        super(magie, magieAct, nom, pvTot, pvAct);
        this.metier = metier;
        this.niveau = niveau;
        this.position= pos;
    }
    public void setMetier(Metier metier) {
        this.metier = metier;
    }
    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }
    
    public Metier getMetier() {
        return metier;
    }
    public int getNiveau() {
        return niveau;
    }

    public Lieu getPosition() {
        return position;
    }

    public void setPosition(Lieu position) {
        this.position = position;
    }



    
}
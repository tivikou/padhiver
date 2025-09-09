package padhiver;
public class Entite{
    protected String nom;
    protected int pvTotal;
    protected int pvActuel;

    
    public Entite(String name, int pvTot, int pvAct){
        this.nom = name;
        this.pvActuel=pvAct;
        this.pvTotal=pvTot;
    }

    public int getPvAct(){
        return this.pvActuel;
    }
    public void setPvAct(int pv){
        this.pvActuel= pv;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPvTotal() {
        return pvTotal;
    }

    public void setPvTotal(int pvTotal) {
        this.pvTotal = pvTotal;
    }
    

    
    
}
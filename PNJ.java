package padhiver;
public class PNJ extends Entite{
    public String message;
    public void parler(){
        System.out.println(this.message);
    }
    public PNJ(String name, int pvTot, int pvAct, String message) {
        super(name, pvTot, pvAct);
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
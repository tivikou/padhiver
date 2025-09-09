package padhiver;
import java.util.HashMap;

public abstract class MetierFactory {

    public MetierFactory(){
        
    }

    public  abstract HashMap <String,Metier> createMetier();

}
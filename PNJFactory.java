package padhiver;
import java.util.HashMap;

public abstract class PNJFactory {

    public PNJFactory(){
        
    }

    public  abstract HashMap <String,PNJ> createPNJ();

}
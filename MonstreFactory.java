package padhiver;
import java.util.HashMap;

public abstract class MonstreFactory {

    public MonstreFactory(){
        
    }

    public  abstract HashMap <String,Monstre> createMonstre();

}
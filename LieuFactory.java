package padhiver;
import java.util.HashMap;

public abstract class LieuFactory {

    public LieuFactory(){
        
    }

    public  abstract HashMap <String,Lieu> createLieu();

}
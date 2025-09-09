package padhiver;
import java.util.HashMap;

public class BasicMetierFactory extends MetierFactory{
    public BasicMetierFactory(){}

    public HashMap <String,Metier> createMetier(){

    Metier barbare = new Metier("Barbare",5,0,9,0);
    Metier guerrier = new Metier("Guerrier",4,2,8,0);
    Metier magicien = new Metier("Magicien",2,0,7,4);


    HashMap <String,Metier> dic = new HashMap <String,Metier> () ;
    dic.put("Barbare",barbare);
    dic.put("Guerrier",guerrier);
    dic.put("Magicien",magicien);

    return dic;


    }

}

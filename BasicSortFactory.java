package padhiver;
import java.util.HashMap;

public class BasicSortFactory extends SortFactory {

    public  BasicSortFactory(){
    }
    public BasicSortFactory createSortFactory(){
        return new BasicSortFactory();
    }
    public HashMap <String,Sort> createSort(){
        Sort souflet_derable = new Sort("soufle_du_dragon_venerable",16,60);
        Sort transfert_de_vie = new Sort("transfert_de_vie",5,12);
        Sort soufle_du_dragon = new Sort("soufle_du_dragon",8,20);
        Sort rayon_de_givre = new Sort("rayon_de_givre",2,4);
        Sort boule_de_feu = new Sort("boule_de_feu",9,15);
        Sort meteore = new Sort("nuee_de_meteore",15,30);
        Sort guerison = new Sort("guerison",10,0);
        Sort nulle = new Sort("Nulle",99,99);
        HashMap <String,Sort> dic = new HashMap <String,Sort> () ;
        dic.put("soufle_du_dragon_venerable",souflet_derable);
        dic.put("transfert_de_vie",transfert_de_vie);
        dic.put("soufle_du_dragon",soufle_du_dragon);
        dic.put("rayon_de_givre",rayon_de_givre);
        dic.put("boule_de_feu",boule_de_feu);
        dic.put("Nulle",nulle);
        dic.put("nuee_de_meteore",meteore);
        dic.put("guerison",guerison);

        return dic;


    }

}

package padhiver;
import java.util.HashMap;


public class BasicMonstreFactory extends MonstreFactory{
    public BasicMonstreFactory(){
        
    }
public HashMap <String,Monstre> createMonstre(){



 BasicSortFactory factory = new BasicSortFactory();
        HashMap <String,Sort> listsSorts = factory.createSort();
                
        Monstre vide = new Monstre(0, 0, "vide", 0, 0, 0, listsSorts.get("Nulle"));
        Monstre venez = new Monstre(48, 48, "Dragon_Venerable", 220, 220, 24, listsSorts.get("soufle_du_dragon_venerable"));
        Monstre jean = new Monstre(0, 0, "Geant1", 90, 90, 25, listsSorts.get("Nulle"));
        Monstre jean2 = new Monstre(0, 0, "Geant2", 90, 90, 25, listsSorts.get("Nulle"));
        Monstre jean3 = new Monstre(0, 0, "Geant3", 90, 90, 25, listsSorts.get("Nulle"));
        Monstre jean4 = new Monstre(0, 0, "Geant4", 90, 90, 25, listsSorts.get("Nulle"));
        Monstre orc1 = new Monstre(0,0,"orc1",8,8,5,listsSorts.get("Nulle"));
        Monstre orc2 = new Monstre(0,0,"orc2",8,8,5,listsSorts.get("Nulle"));
        Monstre orc3 = new Monstre(0,0,"orc3",8,8,5,listsSorts.get("Nulle"));
        Monstre orc4 = new Monstre(0,0,"orc4",8,8,5,listsSorts.get("Nulle"));
        Monstre orc5 = new Monstre(0,0,"orc5",8,8,5,listsSorts.get("Nulle"));

        Monstre gobl1 = new Monstre(0,0,"gobelin1",4,4,4,listsSorts.get("Nulle"));
        Monstre gobl2 = new Monstre(0,0,"gobelin2",4,4,4,listsSorts.get("Nulle"));
        Monstre chauve1 = new Monstre(0,0,"chauve_souris_1",6,6,5,listsSorts.get("Nulle"));
        Monstre chauve2 = new Monstre(0,0,"chauve_souris_2",6,6,5,listsSorts.get("Nulle"));
        Monstre chauve3 = new Monstre(0,0,"chauve_souris_3",6,6,5,listsSorts.get("Nulle"));
        Monstre necro = new Monstre(10,10,"Necromant",30,30,8,listsSorts.get("transfert_de_vie"));
        Monstre drag = new Monstre(24,24,"Dragon",70,70,12,listsSorts.get("soufle_du_dragon"));
        Monstre drag2 = new Monstre(24,24,"Dragon2",70,70,12,listsSorts.get("soufle_du_dragon"));
        Monstre drag3 = new Monstre(24,24,"Dragon3",70,70,12,listsSorts.get("soufle_du_dragon"));

        HashMap <String,Monstre> dic = new HashMap <String,Monstre> () ;
        dic.put("Geant2",jean2);
        dic.put("Geant3",jean3);
        dic.put("Geant4",jean4);
        dic.put("orc3",orc3);
        dic.put("orc4",orc4);
        dic.put("orc5",orc5);
        dic.put("Dragon2",drag2);
        dic.put("Dragon3",drag3);
        dic.put("vide",vide);
        dic.put("Geant1",jean);
        dic.put("Dragon_Venerable",venez);
        dic.put("orc1",orc1);
        dic.put("orc2",orc2);
        dic.put("gobelin1",gobl1);
        dic.put("gobelin2",gobl2);
        dic.put("chauve_souris_1",chauve1);
        dic.put("chauve_souris_2",chauve2);
        dic.put("chauve_souris_3",chauve3);
        dic.put("Necromant",necro);
        dic.put("Dragon",drag);

        return dic;


    }

}

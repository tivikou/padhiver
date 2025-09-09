package padhiver;
import java.util.HashMap;

public class BasicLieuFactory extends LieuFactory{
    public BasicLieuFactory(){}

public HashMap <String,Lieu> createLieu(){



        BasicPNJFactory factory = new BasicPNJFactory();
        BasicMonstreFactory factory2 = new BasicMonstreFactory();
        HashMap <String,PNJ> listsPNJ = factory.createPNJ();
        HashMap <String,Monstre> listsMonstre = factory2.createMonstre();
       

        PNJ[] p ={listsPNJ.get("PNJ_1"), listsPNJ.get("PNJ_2") };
        PNJ[] p1 ={listsPNJ.get("PNJ_3") };
        PNJ[] p2 ={listsPNJ.get("PNJ_4") };
        PNJ[] p3 ={listsPNJ.get("vide")};
        PNJ[] p5 = {listsPNJ.get("PNJ_5")};
        PNJ[] p6 = {listsPNJ.get("PNJ_6"),listsPNJ.get("PNJ_7")};
        PNJ[] p8 = {listsPNJ.get("PNJ_8"),listsPNJ.get("PNJ_9")};

        Lieu[] l = {};
        Monstre[] m= {listsMonstre.get("vide")};
        Monstre[] m1= {listsMonstre.get("orc1"),listsMonstre.get("orc2")};
        Monstre[] m2= {listsMonstre.get("gobelin1"),listsMonstre.get("gobelin2")};
        Monstre[] m3= {listsMonstre.get("chauve_souris_1"),listsMonstre.get("chauve_souris_2"),listsMonstre.get("chauve_souris_3")};
        Monstre[] m4= {listsMonstre.get("Necromant")};
        Monstre[] m5= {listsMonstre.get("Dragon")};
        Monstre[] m6= {listsMonstre.get("orc3"),listsMonstre.get("orc4"),listsMonstre.get("orc5")};
        Monstre[] m7= {listsMonstre.get("Geant1"),listsMonstre.get("Geant2")};
        Monstre[] m8= {listsMonstre.get("Geant3"),listsMonstre.get("Geant4")};
        Monstre[] m9= {listsMonstre.get("Dragon2"),listsMonstre.get("Dragon3")};
        Monstre[] m10= {listsMonstre.get("Dragon_Venerable")};


        Lieu padhiver = new Lieu("Padhiver", l, p, m);
        Lieu route_du_nord = new Lieu("Route_du_nord",l,p1, m);
        Lieu route_du_sud = new Lieu("Route_du_sud",l,p2,m1);
        Lieu forêt = new Lieu("Foret", l, p3, m2);
        Lieu marais_des_mort = new Lieu("Marais_des_morts",l, p3,m3);
        Lieu crypte = new Lieu("Crypte", l, p3,m4);
        Lieu volcan = new Lieu("Volcan", l, p3,m5);
        Lieu luskan = new Lieu("Luskan", l, p5,m);
        Lieu eau = new Lieu("Eauprofonde", l, p6,m);
        Lieu mirabar = new Lieu("Mirabar", l, p8,m);
        Lieu route_riviere = new Lieu("Route_riviere",l,p3, m6);
        Lieu route_sud_est = new Lieu("Route_sud_est",l,p3,m7);
        Lieu route_nord_est = new Lieu("Route_nord_est",l,p3,m8);
        Lieu montagne = new Lieu("Montagne", l, p3,m9);
        Lieu haute_montagne = new Lieu("Haute_Montagne", l, p3,m);
        Lieu pic = new Lieu("Pic_du_monde", l, p3,m10);


        Lieu[] f={forêt};
        Lieu[] f2={route_du_nord,volcan};
        Lieu[] f3={forêt,padhiver,luskan};
        Lieu[] f4={marais_des_mort};
        Lieu[] f5={crypte,route_du_sud};
        Lieu[] f6={marais_des_mort,padhiver,eau,montagne};
        Lieu[] f7={route_du_nord,route_du_sud};
        Lieu[] f8={route_du_nord,route_riviere};
        Lieu[] f9={route_du_sud,route_sud_est};
        Lieu[] f10={luskan,mirabar};
        Lieu[] f11={eau,route_nord_est};
        Lieu[] f12={route_riviere,route_nord_est};
        Lieu[] f13={route_sud_est,mirabar};
        Lieu[] f14={route_du_sud,haute_montagne};
        Lieu[] f15={montagne,pic};
        Lieu[] f16={haute_montagne};

    
        volcan.setLieuxAccessible(f);
        forêt.setLieuxAccessible(f2);
        route_du_nord.setLieuxAccessible(f3);
        crypte.setLieuxAccessible(f4);
        marais_des_mort.setLieuxAccessible(f5);
        route_du_sud.setLieuxAccessible(f6);
        padhiver.setLieuxAccessible(f7);
        luskan.setLieuxAccessible(f8);
        eau.setLieuxAccessible(f9);
        route_riviere.setLieuxAccessible(f10);
        route_sud_est.setLieuxAccessible(f11);
        mirabar.setLieuxAccessible(f12);
        route_nord_est.setLieuxAccessible(f13);
        montagne.setLieuxAccessible(f14);
        haute_montagne.setLieuxAccessible(f15);
        pic.setLieuxAccessible(f16);

    

         HashMap <String,Lieu> dic = new HashMap <String,Lieu> () ;
        dic.put("Volcan",volcan);
        dic.put("Foret",forêt);
        dic.put("Route_du_nord",route_du_nord);
        dic.put("Crypte",crypte);
        dic.put("Marais_des_morts",marais_des_mort);
        dic.put("Route_du_sud",route_du_sud);
        dic.put("Padhiver",padhiver);
        dic.put("Eau_profonde",eau);
        dic.put("Luskan",luskan);
        dic.put("Route_riviere",route_riviere);
        dic.put("Route_sud_est",route_sud_est);
        dic.put("Mirabar",mirabar);
        dic.put("Route_nord_est",route_nord_est);
        dic.put("Montagne",montagne);
        dic.put("Haute_montagne",haute_montagne);
        dic.put("Pic_du_monde",pic);
        
        return dic;

    }

}

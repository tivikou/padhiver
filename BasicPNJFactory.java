package padhiver;
import java.util.HashMap;

public class BasicPNJFactory extends PNJFactory{

    public BasicPNJFactory(){
        
    }

    public HashMap <String,PNJ> createPNJ(){
    
        PNJ vide = new PNJ("vide", 0, 0,"vide");
        PNJ pnj1 = new PNJ("PNJ_1",7,2,"Bonjour jeune pousse, je suis a l'article de la mort et me taper ne te fera rien ACHEVE MOI SI TU L'OSE!!!");
        PNJ pnj2 = new PNJ("PNJ_2",7,7,"Bonjour petit scarabée, n'ecoute pas mon con frère il est vieux et malade ");
        PNJ pnj3 = new PNJ("PNJ_3",7,5,"Bonjour grand scarabée, savais-tu qu'un dragon règne sur le volcan ??? moi pas j'y ai perdu une jambe la semaine dernière!");
        PNJ pnj4 = new PNJ("PNJ_4",1,90,"AHHHHHHHHHHHHHHHHHH des monstres !!!!!!");
        PNJ pnj5 = new PNJ("PNJ_5",1,90,"Je me fais chier tout seul");
        PNJ pnj6 = new PNJ("PNJ_6",1,90,"Beuh j'ai trouvé un rat petit dans les egouts");
        PNJ pnj7 = new PNJ("PNJ_7",1,90,"Comment ça ya des rats ???!");
        PNJ pnj8 = new PNJ("PNJ_8",1,90,"Un peu faible non? Regarde mes techniques pour tripler tes degats");
        PNJ pnj9 = new PNJ("PNJ_9",2,90,"ABRACADABRAMAGIKAZAMA, je t'aprend un sort");
        HashMap <String,PNJ> dic = new HashMap <String,PNJ> () ;
        dic.put("vide",vide);

        dic.put("PNJ_1",pnj1);
        dic.put("PNJ_2",pnj2);
        dic.put("PNJ_3",pnj3);
        dic.put("PNJ_4",pnj4);
        dic.put("PNJ_5",pnj5);
        dic.put("PNJ_6",pnj6);
        dic.put("PNJ_7",pnj7);
        dic.put("PNJ_8",pnj8);
        dic.put("PNJ_9",pnj9);
        return dic;


    }

}

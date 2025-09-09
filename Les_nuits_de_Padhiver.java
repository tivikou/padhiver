package padhiver;
// import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;
// import java.util.Random;

public class Les_nuits_de_Padhiver{



public static void initpadhiver (){

    BasicSortFactory sortFactory = new BasicSortFactory();
    sortFactory = sortFactory.createSortFactory();
    HashMap <String,Sort> dicSorts = sortFactory.createSort();
    BasicMonstreFactory monstreFactory = new BasicMonstreFactory();
    HashMap <String,Monstre> dicMonstre = monstreFactory.createMonstre();
    padhiver.BasicPNJFactory PNJFactory = new BasicPNJFactory();
    HashMap <String,PNJ> dicPNJ = PNJFactory.createPNJ() ;
    BasicMetierFactory metierFactory = new BasicMetierFactory();
    HashMap <String,Metier> dicMetier = metierFactory.createMetier() ;
    BasicLieuFactory LieuFactory = new BasicLieuFactory();
    HashMap <String,Lieu> dicLieu = LieuFactory.createLieu() ;
    boolean appris = false;
    boolean triple = true;

    System.out.print("\n------------------------------------------\n\n");
    String asciiArt =
    "  _____          _ _     _                  _____ _____ \n" +
    " |  __ \\        | | |   (_)                |_   _|_   _|\n" +
    " | |__) |_ _  __| | |__  ___   _____ _ __    | |   | |  \n" +
    " |  ___/ _` |/ _` | '_ \\| \\ \\ / / _ \\ '__|   | |   | |  \n" +
    " | |  | (_| | (_| | | | | |\\ V /  __/ |     _| |_ _| |_ \n" +
    " |_|   \\__,_|\\__,_|_| |_|_| \\_/ \\___|_|    |_____|_____|\n";

    System.out.println(asciiArt);
    System.out.print("\n------------------------------------------\n\n");

    // creation du perso;
    int v = 0;
    Metier met=dicMetier.get("Barbare");
    Scanner classe = new Scanner(System.in);
    while (v!=1){
    System.out.println("Choisis ton métier !\n1- Barbare\n2- Guerrier\n3- Magicien\n");
    
    String rep = classe.nextLine();
    if (rep.equals("1")){
        met = dicMetier.get("Barbare");
        v=1;
    }
    if (rep.equals("2")){
        met = dicMetier.get("Guerrier");
        v=1;
    }
    if (rep.equals("3")){
        met = dicMetier.get("Magicien");
        v=1;
    }
    }
    System.out.println("quel est votre nom ?");
    String nom = classe.nextLine();

    int magie = met.getMagieniv();
    int pv = met.getPvniv();

    PJ pj = new PJ(magie,magie,nom,pv,pv,dicLieu.get("Padhiver"),met,1);

    // lancement du jeu
    int b=0;
    int b1=0;
    int b2=0;
    while (pj.niveau<20 && pj.pvActuel>0 ){

        if (pj.getNiveau()==6 && b!=1){
            dicSorts.get("rayon_de_givre").setDegats(8);
            dicSorts.get("boule_de_feu").setDegats(30);
            dicSorts.get("nuee_de_meteore").setDegats(60);
            b=1;
        }
        if (pj.getNiveau()==12 && b1!=1){
            dicSorts.get("rayon_de_givre").setDegats(12);
            dicSorts.get("boule_de_feu").setDegats(45);
            dicSorts.get("nuee_de_meteore").setDegats(90);
            b1=1;
        }
        if (pj.getNiveau()==18 && b2!=1){
            dicSorts.get("rayon_de_givre").setDegats(16);
            dicSorts.get("boule_de_feu").setDegats(60);
            dicSorts.get("nuee_de_meteore").setDegats(120);
            b2=1;
        }

        System.out.print("Vous êtes à "+pj.position.getNom()+", \nVous pouvez vous rendre à : ");
        for(int pedrito=0 ; pedrito<pj.position.getLieuxAccessible().length;pedrito++){
                System.out.print(pj.position.getLieuxAccessible()[pedrito].getNom()+" " );
            }
        if (!(pj.getPosition().toString().equals("vide"))){
            
            System.out.print("\nil y a des monstres : ");
            for(int pedrito=0 ; pedrito<pj.position.getLieuxMonstre().length;pedrito++){
                System.out.print(pj.position.getLieuxMonstre()[pedrito].getNom()+" " );
            }
        }
        if (!(pj.getPosition().getvidePNJ().equals("vide"))){
            System.out.print("\nil y a des habitants : ");
            for(int pedrito=0 ; pedrito<pj.position.getLieuxpnj().length;pedrito++){
                System.out.print(pj.position.getLieuxpnj()[pedrito].getNom()+" " );
            }
        }
        System.out.print("\n------------------------------------------\n");
        System.out.print("\n"+pj.getNom()+" | PV:"+pj.getPvAct()+"/"+pj.getPvTotal()+" | MANA:"+pj.getMagieActuel()+"/"+pj.getMagie()+"\n"+" | NIVEAU :"+pj.getNiveau());
        System.out.print("\n------------------------------------------\n");
        System.out.print("\n \nActions possibles : \n");
        if (!(pj.getPosition().toString().equals("vide"))){
            System.out.print("\n- Attaquer(monstre) [degats: "+pj.getMetier().getArme()+"]\n");
            if (pj.getMetier().getNom().equals("Magicien")){
                System.out.print("\n- LancerSort(monstre,sort)\n\t[rayon_de_givre | cout: 2 mana | degats: "+dicSorts.get("rayon_de_givre").getDegats()+"]\n\t[boule_de_feu | cout: 9 mana | degats: "+dicSorts.get("boule_de_feu").getDegats()+"]\n");
                if (appris) {System.out.println("\t[nuee_de_meteore | cout: 15 mana | degats: "+dicSorts.get("nuee_de_meteore").getDegats()+"]\n");}
                System.out.print("\n- Guerison() [cout: 10 mana]\n");
            }
        }
        else {
            System.out.print("\n- SeReposer()\n");
        }
        if (!(pj.getPosition().getvidePNJ().equals("vide"))){
            System.out.print("\n- Parler(pnj)\n");
        }


    
        System.out.println("\n- SeDeplacer(lieu)\n");
        boolean erreur = true;
        String jac = classe.nextLine();
        int i;
        int j;
        String choix="";
        String paramètre="";
        try {
            i = jac.indexOf("(");
            j = jac.indexOf(")");
            choix = jac.substring(0, i);
            paramètre = jac.substring(i+1, j);
        } catch (Exception ee){
            erreur = true;
        }

        System.out.print("\n");



        if (choix.equals("Attaquer")){
            Lieu pos = pj.getPosition();
            for (int arab=0;arab<pos.getLieuxMonstre().length;arab++){
                if (pos.getLieuxMonstre()[arab].getNom().equals(paramètre)){
                    System.out.print("vous attaquez "+pos.getLieuxMonstre()[arab].getNom()+", il perd "+pj.metier.getArme()+" points de vie\n");
                    pj.Attaquer(pos.getLieuxMonstre()[arab],pj);
                    erreur = false;
                }
            }
        }

        if (choix.equals("LancerSort")){
            String mob="";
            String sort="";
            try {
            int u = paramètre.indexOf(",");
            mob = paramètre.substring(0,u);
            sort = paramètre.substring(u+1);
            } catch (Exception e) {
                erreur=true;
            }
            Lieu pos = pj.getPosition();
            for (int arab=0;arab<pos.getLieuxMonstre().length;arab++){
                if (pos.getLieuxMonstre()[arab].getNom().equals(mob)){

                    if (sort.equals(dicSorts.get("boule_de_feu").getNom())){
                        pj.LancerSort(pos.getLieuxMonstre()[arab],dicSorts.get("boule_de_feu"),pj);
                    }
                    if(sort.equals(dicSorts.get("rayon_de_givre").getNom())){
                        pj.LancerSort(pos.getLieuxMonstre()[arab],dicSorts.get("rayon_de_givre"),pj);
                    }
                    if(sort.equals(dicSorts.get("nuee_de_meteore").getNom())){
                        pj.LancerSort(pos.getLieuxMonstre()[arab],dicSorts.get("nuee_de_meteore"),pj);
                    }
                    if(sort.equals(dicSorts.get("guerison").getNom())){
                        System.out.print("vous lancez guerison, vous récuperez tout vos points de vie \n");
                        pj.Guerison(dicSorts.get("guerison"), pj);
                    }
                    erreur = false;
                }
            }
        }

        if (choix.equals("Guerison")){
            pj.Guerison(dicSorts.get("guerison"), pj);
            erreur = false;
        }






        if (choix.equals("SeReposer")){
            pj.SeReposer(pj);
            erreur = false;
        }
        if (choix.equals("Parler")){
            Lieu pos = pj.getPosition();
            for (int arab=0;arab<pos.getLieuxpnj().length;arab++){
                if (pos.getLieuxpnj()[arab].getNom().equals(paramètre)){
                    int test = pj.Parler(pos.getLieuxpnj()[arab],pj);
                    if (test==9){
                        appris=true;
                    }
                    if (test==8 && triple){
                        pj.getMetier().setArme(pj.getMetier().getArme()*3);
                        triple=false;
                    }
                    erreur = false;
                }
            }
        }
        if (choix.equals("SeDeplacer")){
            pj.SeDeplacer(paramètre,pj);
            erreur = false;
        }

        
        if (erreur){
            System.out.println("ERRROR DETECTED");
        }


        
        System.out.print("\n------------------------------------------\n");


        try {
            // Mettre en pause le processus pendant 1000 millisecondes (1 seconde)
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace(); // Gérer l'exception si elle se produit
        }
    }

    if (pj.niveau>=20){

        asciiArt =
        "                                   .'''.       \n" +
        "       .'''.      .        *''*    :_\\/_:     . \n" +
        "      :_\\/_:   _\\(/_  .:.*_\\/_*   : /\\ :  .'.:.'. \n" +
        "  .'''.: /\\ :   ./)\\   ':'* /\\ * :  '..'.  -=:o:=- \n" +
        " :_\\/_:'.:::.    ' *''*    * '.\\'/.' _\\(/_'.':'.'\n" +
        " : /\\ : :::::     *_\\/_*     -= o =-  /)\\    '  * \n" +
        "  '..'  ':::'     * /\\ *     .'/\\.\\'.   '\n" +
        "      *            *..*         :";
    
        System.out.println(asciiArt);
        asciiArt =
            "       ____                       \n" +
            "       | __ ) _ __ __ ___   _____  \n" +
            "       |  _ \\| '__/ _` \\ \\ / / _ \\ \n" +
            "       | |_) | | | (_| |\\ V / (_) |\n" +
            "       |____/|_|  \\__,_| \\_/ \\___/ \n";

        System.out.println(asciiArt);
        asciiArt =
        "                                   .'''.       \n" +
        "       .'''.      .        *''*    :_\\/_:     . \n" +
        "      :_\\/_:   _\\(/_  .:.*_\\/_*   : /\\ :  .'.:.'. \n" +
        "  .'''.: /\\ :   ./)\\   ':'* /\\ * :  '..'.  -=:o:=- \n" +
        " :_\\/_:'.:::.    ' *''*    * '.\\'/.' _\\(/_'.':'.'\n" +
        " : /\\ : :::::     *_\\/_*     -= o =-  /)\\    '  * \n" +
        "  '..'  ':::'     * /\\ *     .'/\\.\\'.   '\n" +
        "      *            *..*         :";
    
        System.out.println(asciiArt);
    } else {
        System.out.print("\nVous êtes mort, vous avez perdu.");
    }


    classe.close();

    }

}
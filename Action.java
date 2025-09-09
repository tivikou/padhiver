package padhiver;
import java.util.Random;
public interface Action {
    public default int SeDeplacer(String lieu,PJ pj){
        Lieu pos = pj.getPosition();
        Lieu lieuacc[] = pos.getLieuxAccessible();
        int len = lieuacc.length;
        for (int i=0;i<len;i++){
            String nom = lieuacc[i].getNom();
            if (nom.equals(lieu)){
                pj.setPosition(lieuacc[i]);
                return 1;
            }
        }
        return 0;
    }
    public default int Parler(PNJ cible, PJ pj){
        System.out.println(cible.getMessage());
        if (cible.getNom().equals("PNJ_8")){
            cible.setMessage("Pas mal les biceps");
            return 8;
        }
        if (cible.getNom().equals("PNJ_9")){
            cible.setMessage("Je t'ai déja enseigné tout mon savoir, tire toi!");
            return 9;

        }
        
        return 0;
    }

    public default void SeReposer(PJ pj){
        int pj_magie_tot = pj.getMagie();
        int pj_pvtot = pj.getPvTotal();
        pj.setPvAct(pj_pvtot);
        pj.setMagieActuel(pj_magie_tot);
    }
    
    public default void Attaquer(Monstre cible, PJ pj){
        int monstrepv = cible.getPvAct();
        int pj_degats = pj.metier.getArme();
        if (monstrepv>0){
            monstrepv = monstrepv - pj_degats;
            cible.setPvAct(monstrepv);
            if (monstrepv<=0){
                Levelup(cible,pj);
            }
            else {
                riposte(cible, pj);
            }
        }
        else {
            monstrepv = monstrepv - pj_degats;
            cible.setPvAct(monstrepv);
        }
    }

    public default int LancerSort(Monstre cible, Sort sort, PJ pj){
        int monstrepv = cible.getPvAct();
        int pj_magie = pj.getMagieActuel();
        int cout_mana = sort.getCout();
        int pj_degats_magique = sort.getDegats();
        if (pj_magie>=cout_mana){
            if (monstrepv > 0){
                System.out.print("vous lancez "+sort.getNom()+"  l'ennemi perd "+sort.getDegats()+ "points de vie \n");
                pj_magie= pj_magie-cout_mana;
                pj.setMagieActuel(pj_magie);
                monstrepv = monstrepv - pj_degats_magique;
                cible.setPvAct(monstrepv);
                if (monstrepv<=0){
                    
                    Levelup(cible,pj);
                }
                else {
                    riposte(cible, pj);
                }
            }
            else {
                pj_magie= pj_magie-cout_mana;
                pj.setMagieActuel(pj_magie);
                monstrepv = monstrepv - pj_degats_magique;
                cible.setPvAct(monstrepv);
            }
            return 1;
        }
        else {
            System.out.print("vous n'avez  pas asser de mana!\n");
            return 0;
        }
    }
     public default void riposte(Monstre cible, PJ pj){
        int monstre_degats = cible.getMonstre_degats();
        int pj_pv = pj.getPvAct();
        Random i = new Random();
        int r = i.nextInt(2);
        int degats_sort = cible.sort.getDegats();
        int cout = cible.sort.getCout();
        int magie = cible.getMagieActuel();
        if ((r == 0) || (magie<cout)) {
            int deg = monstre_degats - pj.metier.getArmure();
            pj_pv = pj_pv-deg;
            pj.setPvAct(pj_pv);
            System.out.print("l'ennemi rispote !! \nvous perdez "+deg+" points de vie \n");
        }
        else {
            if(cible.sort.getNom().equals("transfert_de_vie")){
                System.out.print("l'ennemi rispote !! \n l'ennemi utilise transfert_de_vie \nvous perdez "+degats_sort+" pv et il recupère 6 points de vie\n");
                int cible_pvActuel= cible.getPvAct();
                cible_pvActuel = cible_pvActuel+6;
                cible.setPvAct(cible_pvActuel);

            }
            pj_pv = pj_pv-degats_sort;
            magie = magie-cout;
            cible.setMagieActuel(magie);
            pj.setPvAct(pj_pv);
            System.out.print("l'ennemi rispote !! \n l'ennemi utilise "+ cible.sort.getNom()+"\nvous perdez "+degats_sort+" points de vie\n");
        }
        
    }

    public default int Guerison(Sort sort, PJ pj){
        int pj_magie = pj.getMagieActuel();
        int cout_mana = sort.getCout();
        if (pj_magie>=cout_mana){
            pj.setPvAct(pj.getPvTotal());
            pj.setMagieActuel(pj.getMagieActuel()-cout_mana);
            System.out.println("vous regagnez vos points de vie");
            return 1;
        }else{
            System.out.println("vous n'avez pas asser de mana");
            return 0;
        }
    }

    public default void Levelup(Monstre cible, PJ pj){
                    pj.setNiveau(pj.getNiveau()+1);
                    System.out.print(cible.getNom()+" a été vaincu, vous gagnez un niveau !\n");
                    cible.setNom(cible.getNom()+"_mort");
                    int mm=pj.metier.getMagieniv();
                    int pp=pj.metier.getPvniv();
                    pj.setMagie(pj.getMagie()+mm);
                    pj.setPvTotal(pj.getPvTotal()+pp);
                    if (pj.getNiveau()%3 == 0){
                        if (pj.getMetier().getNom().equals("Magicien")){
                            pj.getMetier().setArme(pj.getMetier().getArme()+2);
                        }
                        if (pj.getMetier().getNom().equals("Guerrier")){
                            pj.getMetier().setArme(pj.getMetier().getArme()+4);
                        }
                        if (pj.getMetier().getNom().equals("Barbare")){
                            pj.getMetier().setArme(pj.getMetier().getArme()+5);
                        }
    }
}
}

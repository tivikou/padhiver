package padhiver;

import java.util.Arrays;

public class Lieu{
    public String nom;
    protected Lieu lieuxAccessible[];
    protected PNJ lieuxpnj[];
    protected Monstre lieuxMonstre[];
    public Lieu(String nom, Lieu[] lieuxAccessible, PNJ[] lieuxpnj, Monstre[] lieuxmonstre) {
        this.nom = nom;
        this.lieuxAccessible = lieuxAccessible;
        this.lieuxpnj = lieuxpnj;
        this.lieuxMonstre = lieuxmonstre;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public Lieu[] getLieuxAccessible() {
        return lieuxAccessible;
    }
    public void setLieuxAccessible(Lieu[] lieuxAccessible) {
        this.lieuxAccessible = lieuxAccessible;
    }
    public PNJ[] getLieuxpnj() {
        return lieuxpnj;
    }
    public void setLieuxpnj(PNJ[] lieuxpnj) {
        this.lieuxpnj = lieuxpnj;
    }
    public Monstre[] getLieuxMonstre() {
        return lieuxMonstre;
    }
    public void setLieuxMonstre(Monstre[] lieuxMonstre) {
        this.lieuxMonstre = lieuxMonstre;
    }
    
    @Override
    public String toString() {
        return lieuxMonstre[0].getNom();
    }

    public String getvidePNJ() {
        return lieuxpnj[0].getNom();
    }

}
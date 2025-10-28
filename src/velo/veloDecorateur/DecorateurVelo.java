package velo.veloDecorateur;

import velo.Velo;
import velo.etat.Etat;
import visiteur.Visiteur;

public abstract class DecorateurVelo implements Velo {

    protected Velo velo;

    public DecorateurVelo(Velo velo){
        this.velo=velo;
    }

    @Override
    public void operation() {
        velo.operation();
    }
    
    public int getPrice() {
        return velo.getPrice();
    }

    public void setPrice(int price) {
        velo.setPrice(price);
    }

    public void showPrice(){
        velo.showPrice();
    }

    public void setEtat(Etat etat){
        velo.setEtat(etat);
    }

    public String getEtat(){
        return velo.getEtat();
    }

    public void depose(){
        velo.depose();
    }

    public void retire(){
        velo.retire();
    }

    public void vole(){
        velo.vole();
    }

    public void accept(Visiteur visiteur) {
        velo.accept(visiteur);
    }

    public int getNbUtilisations() {
        return velo.getNbUtilisations();
    }

    public int add1NbUtilisations() {
        return velo.add1NbUtilisations();
    }

    public void resetNbUtilisations(){
        velo.resetNbUtilisations();
    }
}

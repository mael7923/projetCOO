package velo;

import velo.etat.DeposeEtat;
import velo.etat.Etat;
import visiteur.Visiteur;

public class ClassicBike implements Velo{

    protected int price;
    protected Etat etat = new DeposeEtat(this);
    // nombre d'utilisation plus de 30 fois, le velo doit etre mis en hors service
    protected int nbUtilisations = 0;

    private void ClassiqueBike(){
        this.price=PRICECLASSIQUEBIKE;
    }

    @Override
    public void operation() {
        System.out.println("Classic Bike");
    }


    public int getPrice() {
        return this.price;
    }

  
    public void setPrice(int price) {
        this.price += price;
    }

    public void showPrice(){
        System.out.println("Total Price: " + this.price);
    }

    public void depose(){
        this.etat.depose();
    }

    public void retire(){
        this.etat.retire();
    }

    public void vole(){
        this.etat.vole();
    }

    public void setEtat(Etat etat){
        this.etat=etat;
    }

    public String getEtat(){
        return this.etat.toString(); 
    }

    @Override
    public void accept(Visiteur visiteur) {
        visiteur.visiter(this);
    }

    public int getNbUtilisations() {
        return nbUtilisations;
    }
    
    public int add1NbUtilisations() {
        return nbUtilisations+=1;
    }

    public void resetNbUtilisations(){
        this.nbUtilisations=0;
    }

    
}

package velo;

import velo.etat.DeposeEtat;
import velo.etat.Etat;

public class ClassicBike implements Velo{

    protected int price;
    protected Etat etat = new DeposeEtat(this);

    private void ClassiqueBike(){
        this.price=PRICECLASSIQUEBIKE;
        this.etat=etat;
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
    

    
}

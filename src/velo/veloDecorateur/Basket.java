package velo.veloDecorateur;

import velo.Velo;

public class Basket extends DecorateurVelo{

    

    public Basket(Velo velo){
        super(velo);
    }

    @Override   
    public void operation() {
        super.operation();
        velo.setPrice(velo.getPrice() + PRICEBASKET);
        System.out.println(" + Basket");
    }

    public int getPrice() {
        return super.getPrice() + PRICEBASKET;
    }

    
    
}
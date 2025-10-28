package velo.veloDecorateur;

import velo.InterfaceVelo;

public class Basket extends DecorateurVelo{

    

    public Basket(InterfaceVelo velo){
        super(velo);
    }

    @Override   
    public void operation() {
        super.operation();
        velo.setPrice(velo.getPrice() + PRICEBASKET);
        System.out.println(" + Basket");
    }
    
}
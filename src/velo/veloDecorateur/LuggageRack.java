package velo.veloDecorateur;

import velo.Velo;

public class LuggageRack extends DecorateurVelo {

    

    public LuggageRack(Velo velo){
        super(velo);
    }

    @Override
    public void operation() {
        super.operation();
        velo.setPrice(velo.getPrice() + PRICELUGGAGERACK);
        System.out.println(" + Luggage Rack");
    }

    public int getPrice() {
        return super.getPrice() + PRICELUGGAGERACK;
    }
}
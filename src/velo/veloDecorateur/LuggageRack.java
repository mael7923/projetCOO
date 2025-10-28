package velo.veloDecorateur;

import velo.InterfaceVelo;

public class LuggageRack extends DecorateurVelo {

    static final int PRICELUGGAGERACK = 20;

    public LuggageRack(InterfaceVelo velo){
        super(velo);
    }

    @Override
    public void operation() {
        super.operation();
        velo.setPrice(velo.getPrice() + PRICELUGGAGERACK);
        System.out.println(" + Luggage Rack");
    }
}
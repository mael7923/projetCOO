package velo.veloDecorateur;

import velo.InterfaceVelo;

public abstract class DecorateurVelo implements InterfaceVelo {

    protected InterfaceVelo velo;

    public DecorateurVelo(InterfaceVelo velo){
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
}

package velo.veloDecorateur;

import velo.Velo;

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
}

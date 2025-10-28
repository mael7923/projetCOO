package velo;

import visiteur.Visiteur;

public class ElectricBike extends ClassicBike{

    public ElectricBike(){
        super();
        this.price = PRICEELECTRICBIKE;
    }

    public void operation() {
        System.out.println("Electric Bike");
    }

    @Override
    public void accept(Visiteur visiteur) {
        visiteur.visiter(this);
    }
    
}
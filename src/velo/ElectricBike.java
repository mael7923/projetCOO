package velo;
public class ElectricBike extends ClassicBike{

    public ElectricBike(){
        super();
        this.price = PRICEELECTRICBIKE;
    }

    public void operation() {
        System.out.println("Electric Bike");
    }
    
}
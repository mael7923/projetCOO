package velo;
import java.util.ArrayList;


public class ClassicBike implements InterfaceVelo{

    protected int price;
         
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

    

    
}

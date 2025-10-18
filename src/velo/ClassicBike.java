package velo;
import java.util.ArrayList;


public class ClassicBike implements InterfaceVelo{
     
    
    @Override
    public void operation() {
        System.out.println("Classic Bike");
    }

    private ClassiqueBike(){
        this.price=20;
    }

    
}

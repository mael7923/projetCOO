import velo.*;
import velo.veloDecorateur.Basket;
import velo.veloDecorateur.LuggageRack;

public class Main {
    public static void main(String[] args) {
        
        InterfaceVelo velosimple = new ClassicBike();
        InterfaceVelo velosimpleB = new Basket(velosimple);
        InterfaceVelo velosimpleBL = new LuggageRack(velosimpleB);

        velosimpleBL.operation();
        velosimpleBL.showPrice();
    }
}


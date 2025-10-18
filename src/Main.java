import velo.*;

public class Main {
    public static void main(String[] args) {
        
        InterfaceVelo velosimple = new ClassicBike();
        InterfaceVelo velosimpleB = new Basket(velosimple);
        InterfaceVelo velosimpleBL = new LuggageRack(velosimpleB);

        velosimpleBL.operation();
    }
}


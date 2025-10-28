import velo.*;
import velo.veloDecorateur.*;
import controle.*;

public class Main {
    public static void main(String[] args) throws Exception {


        CentreDeControle centre = CentreDeControle.getInstance();

        // 10 < 15 < 20 pas d'exception
        centre.creerStation(15);
      
        
        
        InterfaceVelo velosimple = new ClassicBike();
        InterfaceVelo velosimpleB = new Basket(velosimple);
        InterfaceVelo velosimpleBL = new LuggageRack(velosimpleB);

        velosimpleBL.operation();
        velosimpleBL.showPrice();

        InterfaceVelo veloElec = new ElectricBike();
        InterfaceVelo velosElecB = new Basket(veloElec);

        velosElecB.operation();
        velosElecB.showPrice();

        Station station0 = centre.getStationById(0);

        station0.deposerVelo(velosimpleBL);
        station0.deposerVelo(velosElecB);

        System.out.println(station0.getVelos());







        

        
    }
}


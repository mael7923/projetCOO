import velo.*;
import velo.veloDecorateur.*;
import controle.*;

public class Main {
    public static void main(String[] args) throws Exception {


        CentreDeControle centre = CentreDeControle.getInstance();

        // 10 < 15 < 20 pas d'exception
        centre.creerStation(15);
      
        
        
        Velo velosimple = new ClassicBike();
        System.out.println(velosimple.getEtat());
        Velo velosimpleB = new Basket(velosimple);
        Velo velosimpleBL = new LuggageRack(velosimpleB);

        velosimpleBL.operation();
        velosimpleBL.showPrice();

        Velo veloElec = new ElectricBike();
        Velo velosElecB = new Basket(veloElec);

        velosElecB.operation();
        velosElecB.showPrice();

        Station station0 = centre.getStationById(0);

        station0.deposerVelo(velosimpleBL);
        station0.deposerVelo(velosElecB);

        System.out.println("station : "+station0.getId()+" "+station0.getVelos());







        

        
    }
}


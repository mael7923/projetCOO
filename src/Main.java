import velo.*;
import velo.veloDecorateur.*;
import controle.*;

public class Main {
    public static void main(String[] args) throws Exception {


        CentreDeControle centre = CentreDeControle.getInstance();

        // 10 < 15 < 20 pas d'exception
        centre.creerStation(15);
      
        
        // création vélos et ajout d'accessoires
        Velo velosimple = new ClassicBike();
        System.out.println(velosimple.getEtat());
        Velo velosimpleB = new Basket(velosimple);
        Velo velosimpleBL = new LuggageRack(velosimpleB);

        // test des opérations
        velosimpleBL.operation();
        velosimpleBL.showPrice();

        // création vélo électrique
        Velo veloElec = new ElectricBike();
        Velo velosElecB = new Basket(veloElec);

        velosElecB.operation();
        velosElecB.showPrice();

        // dépôt des vélos dans la station 0
        Station station0 = centre.getStationById(0);

        // dépôt vélos
        station0.deposerVelo(velosimpleBL);
        station0.deposerVelo(velosElecB);

        System.out.println("station : "+station0.getId()+" "+station0.getVelos());

        // cree plusieur velo pour tester la redistribution
        for(int i=0; i<15; i++){
            Velo v = new ClassicBike();
            station0.deposerVelo(v);
        }
        System.out.println("nb velos station 0 : "+station0.getNbVelos());

        // création d'une station vide 
        centre.creerStation(15);

        // redistribution classique
        centre.setStrategy(new strategie.Classique());
        centre.redistribuer();
        System.out.println("nb velos station 0  : "+station0.getNbVelos());





        

        
    }
}


import velo.*;
import velo.veloDecorateur.*;
import visiteur.*;

import java.nio.ReadOnlyBufferException;

import controle.*;
import simulation.Simulation;
import user.User;

public class Main {
    public static void main(String[] args) throws Exception {


        Simulation simulation = new Simulation(20); // 20 intervalles
        simulation.lancer();
/** 
        CentreDeControle centre = CentreDeControle.getInstance();
        // création stations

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


*/
        //cree une station vide 
        CentreDeControle centre = CentreDeControle.getInstance();
        centre.creerStation(15);
        Station station2 = centre.getStationById(2);

        //utilisation un velo 31 fois pour le mettre hors service
        Velo veloTest = new ClassicBike();
        for(int i=0; i<34; i++){
            try{
                System.out.println("utilisation numero :"+(i+1));
                station2.deposerVelo(veloTest);
                Velo v = station2.retirerVelo();
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
            /* 
        System.out.println("etat velo :"+veloTest.getEtat());

        // test visiteur
        Visiteur reparateur = new Reparateur();
        veloTest.accept(reparateur);
        System.out.println("etat velo :"+veloTest.getEtat());



        // cree un station et des users pour tester la location de velo
         centre.creerStation(10);
        Station station3 = centre.getStationById(3);
        station3.deposerVelo(new ClassicBike());
        station3.deposerVelo(new ElectricBike());


        User user1 = new User("1", 50);
        User user2 = new User("2", 0);

        // user1 loue un velo
    
        user1.louerVelo(station3);

        // user2 essaye de louer un velo mais n'a pas assez d'argent
        user2.louerVelo(station3);



        // affichage de price velo 
        Velo v1 = new ClassicBike();
        Velo v2 = new ElectricBike();
        v1.showPrice();
        v2.showPrice();

        // ajout accessoires
        Velo v3 = new Basket(v1);
        Velo v4 = new LuggageRack(v3);
        v4.showPrice();
        

*/



        
    }
}


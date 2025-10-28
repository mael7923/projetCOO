package visiteur;

import velo.*;

public class Reparateur implements Visiteur {

    @Override
    public void visiter(ClassicBike velo) {
        // a faire
        System.out.println("Réparation des vélos en cours...");
    }

    @Override
    public void visiter(ElectricBike velo) {
        // a faire
        System.out.println("Réparation des vélos en cours...");
    }
    
}

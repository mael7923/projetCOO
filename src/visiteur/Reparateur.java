package visiteur;

import velo.*;
import velo.etat.DeposeEtat;

public class Reparateur implements Visiteur {

    @Override
    public void visiter(ClassicBike velo) {
        velo.setEtat(new DeposeEtat(velo));
        velo.resetNbUtilisations();
        System.out.println("Réparation des vélos en cours...");
    }

    @Override
    public void visiter(ElectricBike velo) {
        // a faire
        System.out.println("Réparation des vélos en cours...");
    }
    
}

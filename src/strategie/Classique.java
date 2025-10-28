package strategie;
import java.util.ArrayList;
import controle.*;
import velo.Velo;


public class Classique implements Redistribution {

    @Override
    public void redistribuer(ArrayList<Station> stations, CentreDeControle centre) {
    
        Station stationPleines = null;
        Station stationVides = null;

        // chercher les stations pleines et vides
        for (Station station : stations) {
            if (station.getNbVelos() == station.getCapacite()) {
                stationPleines = station;
            }
            if (station.getNbVelos() <= 0) {
                stationVides = station;
            }

            // si 
            if (stationPleines != null && stationVides != null) {
                try {
                    for (int i = 0; i < stationPleines.getCapacite() /2; i++) {
                        Velo velo = stationPleines.retirerVelo();
                        stationVides.deposerVelo(velo);
                    }
                } catch (Exception e) {

                    }
            }
        }
    }
    
}

package controle;

import java.util.*;
import velo.*;

public class CentreDeControle {

    //singleton
    private static CentreDeControle instance = null;
    //dictionaire idStation -> Station
    private HashMap<Integer, Station> stations = new HashMap<>();
    private int compteurId = 0;

    private CentreDeControle() {}

    public static CentreDeControle getInstance() {
        if (instance == null) {
            instance = new CentreDeControle();
        }
        return instance;
    }

    // 💡 Factory Method
    public void creerStation(int capacite) throws Exception {
        if (capacite < 10 || capacite > 20) {
            throw new Exception("Capacité invalide");
        }
        Station s = new Station(compteurId, capacite);
        stations.put(compteurId, s);
        
        System.out.println("Nouvelle station créée : " + compteurId + " (capacité " + capacite + ")");
        compteurId++;
    }

    
    public Collection<Station> getStations() {
        return stations.values();
    }

    public Station getStationById(int id) {
        return stations.get(id);
    }
}
package controle;

import java.util.*;

import visiteur.Reparateur;
import visiteur.Visiteur;
import strategie.*;
import velo.Velo;

public class CentreDeControle {
    

    //singleton
    private static CentreDeControle instance = null;
    //dictionaire idStation -> Station
    private HashMap<Integer, Station> stations = new HashMap<>();
    private int compteurId = 0;

    private Redistribution strategy;

    private CentreDeControle(){
        this.strategy = new Classique();
    }

    public static CentreDeControle getInstance() {
        if (instance == null) {
            instance = new CentreDeControle();
        }
        return instance;
    }

    //factory method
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

    public void setStrategy(Redistribution strategy) {
        this.strategy = strategy;
    }

    public void redistribuer() {
        if (this.strategy != null) {
            ArrayList<Station> stationList = new ArrayList<>(stations.values());
            this.strategy.redistribuer(stationList, this);
        }
    }
    public int getNbStations(){
        return this.stations.size();
    }

    public void verifierRedistribution(){
        redistribuer();
    }

    public void gererVelosHorsService(){
        ArrayList<Station> stationList = new ArrayList<>(stations.values());
        for(Station station : stationList){
            ArrayList<Velo> velos = station.getVelos();
            Iterator<Velo> iterator = velos.iterator();
            while(iterator.hasNext()){
                Velo velo = iterator.next();
                if(velo.getEtat().equals("Hors service")){
                    Visiteur reparateur = new Reparateur();
                    velo.accept(reparateur);
                }
            }
        }
    }
}
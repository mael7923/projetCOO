package simulation;

import controle.CentreDeControle;
import controle.Station;
import velo.*;
import velo.veloDecorateur.*;
import user.User;
import java.util.*;

public class Simulation {
    private Horloge horloge;
    private CentreDeControle centreControle = CentreDeControle.getInstance();
    private List<User> utilisateurs;
    private Random random;
    private int dureeSimulation;
    
    // Paramètres configurables
    private static final int NB_DEPOTS_RETRAITS_MAX = 5;
    private static final int NB_UTILISATEURS = 10;
    
    public Simulation(int dureeSimulation) throws Exception {
        this.horloge = new Horloge();
        this.centreControle = this.centreControle;
        this.utilisateurs = new ArrayList<>();
        this.random = new Random();
        this.dureeSimulation = dureeSimulation;
        
        initialiserSimulation();
    }
    
    public void initialiserSimulation() throws Exception {
        for (int i = 0; i <= 5; i++) { // cree 6 stations
            centreControle.creerStation(10 + random.nextInt(11)); // 10-20
        }
            // Ajouter velo chaque station
        for (int j = 0; j <= 5; j++) {
            Station station = centreControle.getStationById(j);
            for (int k = 0; k < 5+ random.nextInt(6); k++) { // 5-10 
                Velo velo = creerVeloAleatoire();
                station.deposerVelo(velo);
            }
        }
        
        // Creer user
        for (int l = 0; l < NB_UTILISATEURS; l++) {
            utilisateurs.add(new User("User" + l, 50));
        }
    }
    
    public Velo creerVeloAleatoire() {

        Velo velo;
        if (random.nextBoolean()) {
            velo = new ClassicBike();
        } else {
            velo = new ElectricBike();
        }
        
        // Ajouter des accessoires aléatoirement
        if (random.nextDouble() < 0.3) {
            velo = new Basket(velo);
        }
        if (random.nextDouble() < 0.3) {
            velo = new LuggageRack(velo);
        }
        
        return velo;
    }
    
    public void lancer() {
        System.out.println("=== DÉBUT DE LA SIMULATION ===\n");
        
        for (int i = 0; i < dureeSimulation; i++) {
            executerIntervalle();
        }
        System.out.println("\n=== FIN DE LA SIMULATION ===");
    }
    
    public void executerIntervalle() {
        horloge.tick();
        
        // depot/retrait
        int nbActions = random.nextInt(NB_DEPOTS_RETRAITS_MAX);
        
        for (int i = 0; i < nbActions; i++) {
            executerActionAleatoire();
        }
        
        // 3. Vérifier si redistribution nécessaire
        centreControle.verifierRedistribution();
        
        // 4. Gérer les vélos hors-service
        centreControle.gererVelosHorsService();
        
    }
    
    public void executerActionAleatoire() {
        User user = utilisateurs.get(random.nextInt(utilisateurs.size()));
        int nb_station = centreControle.getNbStations();
        Station station = centreControle.getStationById(random.nextInt(nb_station));
        
        boolean retrait = random.nextBoolean();
        
        if (retrait && station.getNbVelos() > 0) {
            if (!user.hasVelo()) {
                user.louerVelo(station);
            } else {
                user.retournerVelo(station);
            }
        }else if (!retrait && user.hasVelo()) {
            user.retournerVelo(station);
        }
    }
    
}


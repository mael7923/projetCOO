package controle;

import velo.*;
import java.util.ArrayList;

public class Station {
    private int id;
    private int capacite;
    private ArrayList<Velo> velos = new ArrayList<>();

    public Station(int id, int capacite) {
        this.id = id;
        this.capacite = capacite;
    }

    public boolean deposerVelo(Velo velo) {
        if (velos.size() < capacite) {
            velo.depose();
            velos.add(velo);
            CentreDeControle.getInstance();
            return true;
        }
        return false;
    }

    public Velo retirerVelo() throws Exception {
        if (!velos.isEmpty()) {
            Velo velo = velos.remove(velos.size() - 1);
            velo.retire();
            CentreDeControle.getInstance();
            return velo; 
        }else{
            throw new Exception("La station est vide.");
        }

    }

    
    public int getId(){
        return this.id;
    }

    public ArrayList<Velo> getVelos(){
        return this.velos;
    }

    public int getNbVelos(){
        return this.velos.size();
    }

    public int getCapacite(){
        return this.capacite;
    }
}

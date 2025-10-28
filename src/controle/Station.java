package controle;

import velo.*;
import java.util.ArrayList;

public class Station {
    private int id;
    private int capacite;
    private ArrayList<InterfaceVelo> velos = new ArrayList<>();

    public Station(int id, int capacite) {
        this.id = id;
        this.capacite = capacite;
    }

    public boolean deposerVelo(InterfaceVelo velo) {
        if (velos.size() < capacite) {
            velos.add(velo);
            CentreDeControle.getInstance();
            return true;
        }
        return false;
    }

    public InterfaceVelo retirerVelo() throws Exception {
        if (!velos.isEmpty()) {
            InterfaceVelo velo = velos.remove(velos.size() - 1);
            CentreDeControle.getInstance();
            return velo; 
        }else{
            throw new Exception("La station est vide.");
        }

    }

    
    public int getId(){
        return this.id;
    }

    public ArrayList<InterfaceVelo> getVelos(){
        return this.velos;
    }
}

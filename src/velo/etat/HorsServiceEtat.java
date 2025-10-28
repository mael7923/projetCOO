package velo.etat;

import velo.*;

public class HorsServiceEtat extends Etat {

    public HorsServiceEtat(Velo velo) {
        super(velo);
    }

    @Override
    public void vole() {
        // un velo hors service ne peut pas etre vole
    }

    @Override
    public void depose() {
        // un velo hors service ne peut pas etre depose
    }

    @Override
    public void retire() {
        System.out.println("Le vélo doit etre retiré par le reparateur.");
    }

    @Override
    public void horsService() {
        // le velo est deja hors service
    }

    public String toString() {
        return "Hors Service";
    }
    
}

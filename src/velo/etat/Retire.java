package velo.etat;
import velo.*;

public class Retire extends Etat {

    public Retire(Velo velo){
        super(velo);
    }

    @Override
    public void getEtat() {
        System.out.println("Le vélo a été retiré de la station.");
    }
    
}

package velo.etat;
import velo.*;

public class Depose extends Etat {

    public Depose(Velo velo){
        super(velo);
    }

    @Override
    public void getEtat() {
        System.out.println("Le vélo est déposé.");
    }
    
    
}

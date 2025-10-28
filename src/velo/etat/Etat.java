package velo.etat;
import velo.*;

public abstract class Etat {

    protected Velo velo;

    protected Etat(Velo velo){
        this.velo=velo;
    }

    public abstract void getEtat();


    
}

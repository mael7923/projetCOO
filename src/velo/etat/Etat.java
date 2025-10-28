package velo.etat;
import velo.*;

public abstract class Etat {

    protected Velo velo;

    protected Etat(Velo velo){
        this.velo=velo;
    }

    public abstract void vole();
    public abstract void depose();
    public abstract void retire();
    public abstract void horsService();

        


    
}

package velo.etat;
import velo.*;

public class DeposeEtat extends Etat {

    public DeposeEtat(Velo velo){
        super(velo);
    }

    @Override
    public void depose() {
        //le velo est deja depose
    }

    public void retire() {
        this.velo.setEtat(new RetireEtat(this.velo));
        System.out.println("Le vélo a été retiré de la station.");
    }

    public void vole() {
        this.velo.setEtat(new VoleEtat(this.velo));
        System.out.println("Le vélo a été volé.");
    }

    @Override
    public void horsService() {
        // un velo depose ne peut pas etre mis hors service directement
    }

    public String toString(){
        return "Depose";
    }
        
    
}

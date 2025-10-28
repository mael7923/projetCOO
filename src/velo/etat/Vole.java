package velo.etat;
import velo.Velo;

public class Vole extends Etat {

    public Vole(Velo velo){
        super(velo);
    }

    @Override
    public void getEtat() {
        System.out.println("Le vélo a été volé.");
    }
    
}

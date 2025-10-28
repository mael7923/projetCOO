package velo.etat;
import velo.*;

public class RetireEtat extends Etat {

    public RetireEtat(Velo velo){
        super(velo);
    }

    @Override
    public void vole() {
        // on ne peut pas voler un vélo déjà retiré
    }

    @Override
    public void depose() {
        this.velo.setEtat(new RetireEtat(velo));
        System.out.println("vous avez depose le velo.");
    }

    @Override
    public void retire() {
        //le velo est deja retire
    }

    public String toString(){
        return "Retire";
    }
    
}

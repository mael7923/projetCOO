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
        if (this.velo.getNbUtilisations() >= Velo.NB_UTILISATIONS_MAX) {
            this.velo.setEtat(new HorsServiceEtat(velo));
            System.out.println("Le vélo a été mis hors service après trop d'utilisations.");
            return;
        }else{
            this.velo.setEtat(new DeposeEtat(velo));
            System.out.println("vous avez depose le velo.");
            this.velo.add1NbUtilisations();

        }
        
    }

    @Override
    public void retire() {
        //le velo est deja retire
    }

    @Override
    public void horsService() {
        // on ne peut pas mettre hors service un vélo déjà retiré
    }

    public String toString(){
        return "Retire";
    }


    
}

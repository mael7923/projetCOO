package velo.etat;
import velo.Velo;


public class Vole extends Etat {

    public Vole(Velo velo){
        super(velo);
    }

    @Override
    public void vole() {
        //on peut pas voler un velo deja vole
    }

    @Override
    public void depose() {
        System.out.println("vous avez depose un velo volé merci :).");
    }

    @Override
    public void retire() {
        //on peut pas retirer un velo vole
    }

    public String toString(){
        return "Vole";
    }
    
}

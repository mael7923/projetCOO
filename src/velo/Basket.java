package velo;
public class Basket extends DecorateurVelo{

    public Basket(InterfaceVelo velo){
        super(velo);
    }

    @Override   
    public void operation() {
        super.operation();
        System.out.println(" + Basket");
    }
}
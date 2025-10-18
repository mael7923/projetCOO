package velo;
public class LuggageRack extends DecorateurVelo {

    public LuggageRack(InterfaceVelo velo){
        super(velo);
    }

    @Override
    public void operation() {
        super.operation();
        System.out.println(" + Luggage Rack");
    }
}
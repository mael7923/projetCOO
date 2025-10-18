package velo;

public abstract class DecorateurVelo implements InterfaceVelo {

    protected InterfaceVelo velo;

    public DecorateurVelo(InterfaceVelo velo){
        this.velo=velo;
    }

    @Override
    public void operation() {
        velo.operation();
    }
    
}

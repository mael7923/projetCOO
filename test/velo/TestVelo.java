package test.velo;

import java.beans.Transient;

import velo.Velo;

public abstract class TestVelo {

    protected Velo velo;

    // factory method pour permettre aux sous−classes
    // de cr´eer une instance du ”bon type”
    protected abstract Velo createVelo();

    /// executee avant chaque methode de test
    @BeforeEach
    public void init(){
        this.velo = this.createVelo();
    }

    @Test
    public void test(){
        // a faire
    }


}
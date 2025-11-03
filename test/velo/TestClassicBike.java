package test.velo;

import velo.*;

public class TestClassicBike extends TestVelo {

    @Override
    protected Velo createVelo() {
        return new ClassicBike();
    }
    
}

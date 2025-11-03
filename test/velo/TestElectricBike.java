package test.velo;

import velo.*;

public class TestElectricBike extends TestVelo {

    @Override
    protected Velo createVelo() {
        return new ElectricBike();
    }
    
}

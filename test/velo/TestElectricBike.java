package test.velo;

import org.junit.Test;

import velo.*;

public class TestElectricBike extends TestVelo {

    @Override
    protected Velo createVelo() {
        return new ElectricBike();
    }

    
}

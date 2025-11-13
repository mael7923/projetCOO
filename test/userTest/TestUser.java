package test.userTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import user.User;
import controle.*;

import static org.junit.Assert.*;

import velo.*;


public class TestUser {


    @Test
    public void testLouerVeloArgent(){
        Station station = new Station(1,15);
        Velo velo = new ClassicBike();
        station.deposerVelo(velo);
        User user = new User("A", 50);
        user.louerVelo(station);
        assertEquals(user.getArgent(), 50.0 - velo.getPrice());
    }

    @Test
    public void testLouerVeloPasAssezArgent(){
        Station station = new Station(1,15);
        Velo velo = new ElectricBike();
        station.deposerVelo(velo);
        User user = new User("B", 5);
        user.louerVelo(station);
        assertEquals(user.getArgent(), 5);
        
    }

    
    
        

    

}

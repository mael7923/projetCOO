package test.user;

import velo.*;
import User;


public class TestUser {


    @Test
    public void testLouerVeloArgent(){
        User user = new User("A", 50.0);
        Velo velo = new ClassicBike();
        user.louerVelo(velo);
        assertEquals(user.getArgent, 50.0 - velo.getPrice());
    }

    @Test
    public void testLouerVeloPasAssezArgent(){
        User user = new User("B", 5.0);
        Velo velo = new ElectricBike();
        assertThrows(user.louerVelo(velo));
    }

    @Test
    public void testLouerVelo
        

    

}

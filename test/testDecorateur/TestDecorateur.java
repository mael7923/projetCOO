package test.testDecorateur;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controle.CentreDeControle;
import velo.*;
import velo.veloDecorateur.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestDecorateur {


    @Test
    public void testDecorateurAjoutePrice(){
        Velo velosimple = new ClassicBike();
        Velo velosimpleB = new Basket(velosimple);
        Velo velosimpleBL = new LuggageRack(velosimpleB);
        velosimpleBL.operation();
        assertEquals(Velo.PRICECLASSIQUEBIKE + Velo.PRICEBASKET + Velo.PRICELUGGAGERACK, velosimpleBL.getPrice());
    }


    
}

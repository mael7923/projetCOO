package test.testDecorateur;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controle.CentreDeControle;
import velo.*;
import velo.veloDecorateur.*;

import static org.junit.jupiter.api.Assertions.*;

public class TestDecorateur {


   

    @Test
    public void testDecorateurBasket(){
        Velo velosimple = new ClassicBike();
        Velo velosimpleB = new Basket(velosimple);
        velosimpleB.operation();
        assertEquals(Velo.PRICECLASSIQUEBIKE + Velo.PRICEBASKET, velosimpleB.getPrice());
    }

    @Test
    public void testDecorateurLuggageRack(){
        Velo velosimple = new ClassicBike();
        Velo velosimpleL = new LuggageRack(velosimple);
        velosimpleL.operation();
        assertEquals(Velo.PRICECLASSIQUEBIKE + Velo.PRICELUGGAGERACK, velosimpleL.getPrice());
    }

    @Test
    public void testDecorateurAjoutePrice(){
        Velo velosimple = new ClassicBike();
        Velo velosimpleB = new Basket(velosimple);
        Velo velosimpleBL = new LuggageRack(velosimpleB);
        velosimpleBL.operation();
        assertEquals(Velo.PRICECLASSIQUEBIKE + Velo.PRICEBASKET + Velo.PRICELUGGAGERACK, velosimpleBL.getPrice());
    }

    @Test
    public void testDecorateurAjoutePriceElectique(){
        Velo veloElectric = new ElectricBike();
        Velo veloElectricB = new Basket(veloElectric);
        Velo veloElectricBL = new LuggageRack(veloElectricB);
        veloElectricBL.operation();
        assertEquals(Velo.PRICEELECTRICBIKE + Velo.PRICEBASKET + Velo.PRICELUGGAGERACK, veloElectricBL.getPrice());
    }




    
}

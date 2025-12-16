package test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;

import velo.*;
import controle.Station;

public class TestStation {
    

    @Test
    public void testAjouteStation(){
        Velo velo = new ClassicBike();
        Velo velo2 = new ClassicBike();
        Velo veloElectrique = new ElectricBike();

        Station station = new Station(1, 10);
        station.deposerVelo(velo);
        station.deposerVelo(velo2);
        station.deposerVelo(veloElectrique);
        assertEquals(3, station.getNbVelos());

    }

    @Test
    public void testPlusDePlace(){
        Velo velo = new ClassicBike();
        Velo velo2 = new ClassicBike();
        Velo velo3 = new ClassicBike();

        Station station = new Station(1, 2);
        station.deposerVelo(velo);
        station.deposerVelo(velo2);
        station.deposerVelo(velo3);
        assertEquals(2, station.getNbVelos());
        // ou est le 3 eme velo -> tester etat
    }

    @Test
    public void testRetirerVeloSansException() throws Exception{
        Velo velo = new ClassicBike();
        Station station = new Station(1, 10);
        station.deposerVelo(velo);
        Velo v = station.retirerVelo();
         System.out.println("Erreur lors du retrait du velo");
        assertEquals(velo, v);
        assertEquals(0, station.getNbVelos());
    }

    @Test
    public void testRetirerVeloAvecException(){
        Station station = new Station(1, 10);
        assertThrows(Exception.class, () -> station.retirerVelo());
    }



}

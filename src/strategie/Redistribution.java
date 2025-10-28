package strategie;

import java.util.ArrayList;

import controle.CentreDeControle;
import controle.Station;

public interface Redistribution {

    public void redistribuer(ArrayList<Station> stations , CentreDeControle centre);
    
}

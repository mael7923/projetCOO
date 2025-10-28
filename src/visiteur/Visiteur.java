package visiteur;

import velo.*;

public interface Visiteur {

    public void visiter(ElectricBike velo);
    public void visiter(ClassicBike velo);
}

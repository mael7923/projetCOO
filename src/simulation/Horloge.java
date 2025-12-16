package simulation;

public class Horloge {
    private int tempsActuel;
    
    public Horloge() {
        this.tempsActuel = 0;
    }
    
    public void tick() {
        tempsActuel++;
    }
    
    public int getTempsActuel() {
        return tempsActuel;
    }
    
    public void reset() {
        tempsActuel = 0;
    }
}
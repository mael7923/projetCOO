

public class User {
    private String name;
    private int argent;
    private Velo velo;

    public User(String name, int argent) {
        this.name = name;
        this.argent = argent;
        this.velo = null;
    }

    public void louerVelo(Velo velo){
        prix int = velo.getPrice();
        if(this.argent >= prix){
            this.argent -= prix;
            this.velo = velo;
            System.out.println(this.name + " a loué un vélo pour " + prix + "€. Argent restant: " + this.argent + "€.");
        } else {
            System.out.println(this.name + " n'a pas assez d'argent pour louer ce vélo.");
        }
    }

    public void retournerVelo(Station station){
        if(this.velo != null){
            station.deposerVelo(this.velo);
            System.out.println(this.name + " a retourné le vélo à la station :" + station.getId());
            this.velo = null;
        } else {
            System.out.println(this.name + " n'a pas de vélo");
        }
    }

}

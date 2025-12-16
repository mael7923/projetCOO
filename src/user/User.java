package user;

import velo.*;
import controle.*;

public class User {
    private String name;
    private int argent;
    private Velo velo;

    public User(String name, int argent) {
        this.name = name;
        this.argent = argent;
        this.velo = null;
    }

    public void ajouterArgent(int montant){
        this.argent += montant;   
    }

    public void louerVelo(Station station){
        try{
            this.velo = station.retirerVelo();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        int prix = velo.getPrice();
        System.out.println("Prix du vélo : " + prix);
        if(this.argent >= prix){
            this.argent -= prix;
            System.out.println(this.name + " a loué un vélo de la station :" + station.getId());
        } else {
            station.deposerVelo(this.velo);
            this.velo = null;
            System.out.println(this.name + " n'a pas assez d'argent pour louer un vélo.");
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

    public int getArgent() {
        return this.argent;
    }

    public Boolean hasVelo(){
        return this.velo != null;
    }

}

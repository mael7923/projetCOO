package velo;

import velo.etat.Etat;
import visiteur.Visiteur;

public interface Velo {

    
    //variables 
    static final int PRICECLASSIQUEBIKE=20;
    static final int PRICEELECTRICBIKE=50;
    static final int PRICELUGGAGERACK = 10;
    static final int PRICEBASKET = 10;
    static final int NB_UTILISATIONS_MAX = 30;


    // decorateur
    public int getPrice();

    public void setPrice(int price);

    public void showPrice();

    public void operation();

    // etat
    public void depose();
    public void retire();
    public void vole();
    
    public void setEtat(Etat etat);

    public String getEtat();

    //visiteur
    public void accept(Visiteur visiteur);

    public int getNbUtilisations();
    public int add1NbUtilisations();
    public void resetNbUtilisations(); 
    





}

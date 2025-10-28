package velo;



public interface InterfaceVelo {

    //
    static final int PRICECLASSIQUEBIKE=20;
    static final int PRICEELECTRICBIKE=50;
    static final int PRICELUGGAGERACK = 10;
    static final int PRICEBASKET = 10;

    public int getPrice();

    public void setPrice(int price);

    public void showPrice();

    public void operation();



}

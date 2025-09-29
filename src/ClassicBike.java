

public class ClassicBike<T extends Accessories>{
     
    protected int price;
    protected List<T> acc;

    private ClassiqueBike(){
        this.price=20;
        this.acc=new ArrayList<>()
    }

    public int getPrince(){
        return this.price
    }

    public List<Accessories> getAcc(){
        return this.acc
    }
    
    public void ajouterAccessoire(T accessoire) {
        acc.add(accessoire);
    }

    
}

enum Laptop{
    Macbook(200),xps(100),Thinkpad,dell(344);
    private int price;
    private Laptop(){
        price=500;
    }
    private Laptop(int price){
        this.price=price;
    }
    public int getPrice(){
        this.price=price;

        return 0;
    }
    public void setPrice(int price){
        this.price=price;
    }

}
public class enumClass2 {
    public static void main(String[] args) {
//        Laptop lap=Laptop.Macbook;
//        System.out.println(lap+":"+lap.getPrice());
        for(Laptop l: Laptop.values()){
            System.out.println(l+":"+l.getPrice());
        }
    }
}

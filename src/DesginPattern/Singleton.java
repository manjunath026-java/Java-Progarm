package DesginPattern;

public class Singleton {
    public static void main(String[] args) {
        Abc obj1=Abc.getInstance();
        Abc obj2=Abc.getInstance();
        Abc obj3=Abc.getInstance();

    }
}
//static instance of class
class Abc{
static Abc obj=new Abc();// create static instance
private Abc(){ //private constructor
    System.out.println("Intance created");
}
public static Abc getInstance() {//get
    return obj;
}
}

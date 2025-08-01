package DesginPattern;

public class LazyInstantiation {
    public static void main(String[] args) {
        Thread t1=new Thread(new Runnable(){
            public void run(){

                Abcd obj=Abcd.getInstance();
            }
        });

        Thread t2=new Thread(new Runnable(){
            public void run(){

                Abcd obj=Abcd.getInstance();
            }
        });
        t1.start();
        t2.start();
    }
}
class Abcd {
    public static Abcd obj;//Eager lazy
    private Abcd(){
        System.out.println("Instance ceatered");
    }
    public static synchronized   Abcd getInstance(){ // instand of u used double checked
        if(obj==null){
            synchronized (Abcd.class){
                if(obj==null){
                    obj=new Abcd();
                }
            }
        }
        return obj;
    }
}

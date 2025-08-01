package Thread;

import jdk.jfr.DataAmount;

public class Program3 {
    private int count=0;
    public static void main(String[] args) throws InterruptedException {
        Program3 p=new Program3();
        p.startthread();
    }
    public  void inc(){
        count++;
    }
    public void startthread() throws InterruptedException{
        Thread t1=new Thread(this::inc);
        Thread t2=new Thread(this::inc);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Count"+count);

    }
}

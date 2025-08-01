package MultipleThreads;

class  A1 implements Runnable{
    public void run(){
        for(int i=0; i<10; i++){
            System.out.println("hi");
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class  B1 implements Runnable{
    public void run(){
        for(int i=0; i<10; i++){
            System.out.println("hello");
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class Progarm2 {
    public static void main(String[] args) {
        Runnable obj1= () ->{
            for(int i=0; i<10; i++){
                System.out.println("hi");
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        Runnable obj2=()->{
            for(int i=0; i<10; i++){
                System.out.println("hello");
                try{
                    Thread.sleep(5);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };

       Thread a=new Thread(obj1);
       Thread b=new Thread(obj2);
        a.start();
        b.start();
    }
}

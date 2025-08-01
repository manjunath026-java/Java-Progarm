package Thread;

public class Program2 {
    public static void main(String[] args) {
        Thread t1=new Thread(()->{
            for(int i=0; i<10; i++){
                System.out.println("Hello"+i);
                try{
                    Thread.sleep(1000);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        });
        t1.start();

    }

}

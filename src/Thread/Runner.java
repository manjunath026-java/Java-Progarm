package Thread;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
class Runner extends Thread{
    @Override
    public void run(){
        for(int i=0; i<10; i++){
            System.out.println("hello"+i);
            try{
                Thread.sleep(10000);
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
class Main {
    public static void main(String[] args) {
                Runner ru=new Runner();
                ru.start();
    }
}

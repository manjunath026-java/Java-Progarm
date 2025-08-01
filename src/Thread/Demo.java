package Thread;

public class Demo {
    public static void main(String[] args) {
        Thread th = new Thread(new Runner());
        th.start();
    }
}
